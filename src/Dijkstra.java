import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra {

    public Map<String, Double> findMinPath(Map<String, List<Node>> graph, String start, String dest){
        Map<String, Double> distances = new HashMap<>();
        PriorityQueue<Node> heap = new PriorityQueue<>((a,b) -> Double.compare(a.distance, b.distance));
        heap.offer(new Node(start, 0.0));

        while(!heap.isEmpty()){

            Node curr = heap.poll();
            String id = curr.id;
            double distance = curr.distance;
            if(distance > distances.getOrDefault(id, Double.MAX_VALUE)) {
                continue;
            }


            for(Node edge : graph.get(id)) {
                String nbid = edge.id;
                double ndist = edge.distance;
                double newdist = distance+ndist;
                if(newdist < distances.getOrDefault(nbid, Double.MAX_VALUE)) {
                    distances.put(nbid, newdist);
                    heap.offer(new Node(nbid, newdist));
                }


            }

        }

        return distances;

    }

    private List<String> createPath(Map<String, Double> distances, String start, String dest) {

        
    }



    public class Node {
        String id;
        double distance;

        public Node(String id, Double distance){
            this.id = id;
            this.distance = distance;
        }
    }

}
