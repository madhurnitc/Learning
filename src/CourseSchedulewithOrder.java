import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class CourseSchedulewithOrder {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if(numCourses == 0 || prerequisites == null || prerequisites.length == 0){
            return new int[numCourses];
        }

        int[] topologicalsort = new int[numCourses];
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        for(int[] prereq : prerequisites){
            int first = prereq[1];
            int second = prereq[0];
            topologicalsort[second]++;
            adjList.computeIfAbsent(first, c->new ArrayList<>()).add(second);
        }

        for(int i =0; i<numCourses; i++){
            if(topologicalsort[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty() && numCourses > 0) {
            int course = queue.poll();
            numCourses--;
            order.add(course);
            for(int nextCourse : adjList.getOrDefault(course, new ArrayList<>())){
                topologicalsort[nextCourse]--;
                if(topologicalsort[nextCourse] == 0){
                    queue.offer(nextCourse);
                    order.add(nextCourse);
                    
                }
            }
            
        }

        return numCourses == 0 ? order.stream().mapToInt(i->i).toArray(): new int[0];
    }

}
