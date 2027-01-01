import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class NetworkDelayTimenew {

        public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adjList = new HashMap<>();
        for(int[] time : times){
            adjList.computeIfAbsent(time[0], t-> new ArrayList<>()).add(new int[]{time[1], time[2]});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1]-b[1]);
        Map<Integer, Integer> distances = new HashMap<>();

        pq.offer(new int[]{k, 0});

        while(!pq.isEmpty()){

            int[] entry = pq.poll();
            int node = entry[0];
            int distance = entry[1];
            if(distance >  distances.get(node)){
                continue;
            }
            for(int[] neighbor : adjList.getOrDefault(node, new ArrayList<>())){

                int nid = neighbor[0];
                int nd = neighbor[1];
                int newDist = distance + nd;
                if(newDist < distances.getOrDefault(nid, Integer.MAX_VALUE)){
                    pq.offer(new int[]{nid, distance});
                    distances.put(nid, distance);
                }
            }
        }

        if(distances.size() != n) {
            return -1;
        }
        return Collections.max(distances.values());
    }

}
