import java.time.Duration;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.*;
import java.util.function.LongSupplier;

/** Thread-safe key-value store with TTL. Keys are indexed by expiry time bucket. */
public class ExpiringKVStore<K, V> implements AutoCloseable {

    private static final long NEVER = Long.MAX_VALUE;

    // Deliberately not a record: entries are compared by identity.
    private static final class Entry<V> {
        final V value;
        final long deadline; // nanos since store creation

        Entry(V value, long deadline) {
            this.value = value;
            this.deadline = deadline;
        }
    }

    private final ConcurrentHashMap<K, Entry<V>> data = new ConcurrentHashMap<>();
    // tick number -> keys whose deadline falls inside that tick
    private final ConcurrentHashMap<Long, Set<K>> buckets = new ConcurrentHashMap<>();
    private final long tickNanos;
    private final LongSupplier clock;
    private final long origin;
    private final ScheduledExecutorService cleaner;

    public ExpiringKVStore(Duration tick) {
        this(tick, System::nanoTime);
    }

    ExpiringKVStore(Duration tick, LongSupplier clock) {
        this.tickNanos = tick.toNanos();
        if (tickNanos <= 0) throw new IllegalArgumentException("tick must be positive");
        this.clock = clock;
        this.origin = clock.getAsLong();
        this.cleaner = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "kv-cleaner");
            t.setDaemon(true);
            return t;
        });
        cleaner.scheduleWithFixedDelay(this::evictExpired, tickNanos, tickNanos, TimeUnit.NANOSECONDS);
    }

    public void put(K key, V value) {
        write(key, value, NEVER);
    }

    public void put(K key, V value, Duration ttl) {
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("ttl must be positive");
        }
        long now = now();
        long n = ttl.toNanos();
        write(key, value, n >= NEVER - now ? NEVER : now + n);
    }

    private void write(K key, V value, long deadline) {
        Objects.requireNonNull(value);
        // compute() makes the value and its index change atomically per key.
        data.compute(key, (k, old) -> {
            if (old != null) unindex(k, old);
            if (deadline != NEVER) index(k, deadline);
            return new Entry<>(value, deadline);
        });
    }

    public V get(K key) {
        Entry<V> e = data.get(key);
        if (e == null) return null;
        if (now() < e.deadline) return e.value;
        data.computeIfPresent(key, (k, cur) -> {
            if (cur != e) return cur; // a newer write won
            unindex(k, cur);
            return null;
        });
        return null;
    }

    public boolean delete(K key) {
        Entry<V> e = data.get(key);
        if (e == null) return false;
        boolean[] live = {false};
        data.computeIfPresent(key, (k, cur) -> {
            live[0] = now() < cur.deadline;
            unindex(k, cur);
            return null;
        });
        return live[0];
    }

    /** Entries physically held, including any expired but not yet swept. */
    public int physicalSize() {
        return data.size();
    }

    void evictExpired() {
        long now = now();
        long currentTick = now / tickNanos;
        for (Long tick : buckets.keySet()) {
            if (tick >= currentTick) continue;
            Set<K> keys = buckets.remove(tick);
            if (keys == null) continue;
            for (K key : keys) {
                data.computeIfPresent(key, (k, e) -> e.deadline <= now ? null : e);
            }
        }
    }

    private long now() {
        return clock.getAsLong() - origin;
    }

    private void index(K key, long deadline) {
        buckets.compute(deadline / tickNanos, (t, set) -> {
            if (set == null) set = ConcurrentHashMap.newKeySet();
            set.add(key);
            return set;
        });
    }

    private void unindex(K key, Entry<V> e) {
        if (e.deadline == NEVER) return;
        buckets.computeIfPresent(e.deadline / tickNanos, (t, set) -> {
            set.remove(key);
            return set.isEmpty() ? null : set;
        });
    }

    @Override
    public void close() {
        cleaner.shutdownNow();
    }

    public static void main(String[] args) throws Exception {
        try (var store = new ExpiringKVStore<String, Integer>(Duration.ofMillis(50))) {
            store.put("a", 1);
            store.put("b", 2, Duration.ofMillis(100));
            System.out.println(store.get("b"));       // 2
            Thread.sleep(300);
            System.out.println(store.physicalSize()); // 1, swept without a read
            System.out.println(store.delete("a"));    // true

            var pool = Executors.newFixedThreadPool(8);
            for (int i = 0; i < 200_000; i++) {
                int n = i;
                pool.execute(() -> {
                    String k = "k" + (n % 500);
                    store.put(k, n, Duration.ofMillis(1 + n % 40));
                    store.get(k);
                    if (n % 7 == 0) store.delete(k);
                });
            }
            pool.shutdown();
            pool.awaitTermination(1, TimeUnit.MINUTES);
            Thread.sleep(300);
            System.out.println(store.physicalSize() + " " + store.buckets.size()); // 0 0
        }
    }
}