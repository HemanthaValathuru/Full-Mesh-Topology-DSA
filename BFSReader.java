import java.util.*;

public class BFSReader {

    public void bfsRead(WorkStation start, FullMeshGraph graphObj) {

        Queue<WorkStation> queue = new LinkedList<>();
        Set<WorkStation> visited = new HashSet<>();
        Map<WorkStation, Integer> level = new HashMap<>();

        queue.add(start);
        visited.add(start);
        level.put(start, 0);

        System.out.println("\nBFS Connection Levels:");

        while (!queue.isEmpty()) {
            WorkStation current = queue.poll();
            System.out.println("Level " + level.get(current) + " -> " + current);

            for (WorkStation neighbor : graphObj.graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    level.put(neighbor, level.get(current) + 1);
                    queue.add(neighbor);
                }
            }
        }
    }
}
