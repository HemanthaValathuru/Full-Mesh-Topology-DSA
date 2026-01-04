import java.util.*;

public class FullMeshGraph {

    HashMap<WorkStation, LinkedList<WorkStation>> graph = new HashMap<>();

    public boolean isValidIP(String ip) {
        String ipRegex =
                "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}" +
                        "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";
        return ip.matches(ipRegex);
    }

    // Check duplicate IP
    public boolean ipExists(String ip) {
        for (WorkStation w : graph.keySet()) {
            if (w.ip.equals(ip)) {
                return true;
            }
        }
        return false;
    }

    // Suggest IP addresses
    public void suggestIPs() {
        System.out.println("Suggested available IP addresses:");

        Set<Integer> usedIPs = new HashSet<>();

        // Collect used IP last octets
        for (WorkStation w : graph.keySet()) {
            String[] parts = w.ip.split("\\.");
            usedIPs.add(Integer.parseInt(parts[3]));
        }

        int shown = 0;
        for (int i = 2; i <= 254 && shown < 5; i++) {
            if (!usedIPs.contains(i)) {
                System.out.println("192.168.1." + i);
                shown++;
            }
        }
    }

    // Check duplicate Name
    public boolean nameExists(String name) {
        for (WorkStation w : graph.keySet()) {
            if (w.name.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    // Add node and auto connect (Full Mesh)
    public void addNode(WorkStation newNode) {

        graph.putIfAbsent(newNode, new LinkedList<>());

        for (WorkStation existing : graph.keySet()) {
            if (!existing.equals(newNode)) {
                graph.get(existing).add(newNode);
                graph.get(newNode).add(existing);
            }
        }

        System.out.println("Node added and connected to all nodes.");
    }

    // Find node by IP
    public WorkStation findNodeByIP(String ip) {
        for (WorkStation w : graph.keySet()) {
            if (w.ip.equals(ip)) {
                return w;
            }
        }
        return null;
    }
}
