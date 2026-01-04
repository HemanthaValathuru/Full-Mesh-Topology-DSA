import java.util.Scanner;

public class Main {

    static final String RED = "\u001B[31m";
    static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FullMeshGraph graph = new FullMeshGraph();
        BFSReader bfs = new BFSReader();

        while (true) {
            System.out.println("\n--- FULL MESH TOPOLOGY ---");
            System.out.println("1. Add Node");
            System.out.println("2. Connection Test");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    String name;
                    String ip;

                    //  LOOP UNTIL UNIQUE NAME IS ENTERED
                    while (true) {
                        System.out.print("Enter Node Name: ");
                        name = sc.nextLine();

                        //  Empty or space-only name
                        if (name.trim().isEmpty()) {
                            System.out.println(RED + "Node name cannot be empty. Please enter a valid name." + RESET);
                            continue;
                        }

                        if (graph.nameExists(name)) {
                            System.out.println(RED+"Node name already exists. Please enter a different name.\n"+RESET);
                        } else {
                            break; // valid name
                        }
                    }

                    //  LOOP UNTIL UNIQUE IP IS ENTERED
                    while (true) {
                        System.out.print("Enter IP Address: ");
                        ip = sc.nextLine();

                        // Invalid format
                        if (!graph.isValidIP(ip)) {
                            System.out.println(RED + "Invalid IP format. Please enter a valid IPv4 address." + RESET);
                            continue;
                        }
                        // Duplicate IP
                        if (graph.ipExists(ip)) {
                            System.out.println(RED+"Duplicate IP not allowed!"+RESET);
                            graph.suggestIPs();
                            System.out.println();
                        } else {
                            break; // valid IP
                        }
                    }

                    //  BOTH NAME & IP ARE VALID
                    WorkStation ws = new WorkStation(name, ip);
                    graph.addNode(ws);
                    System.out.println("----------------------------------------");
                    break;

                case 2:
                    System.out.print("Enter IP Address for connection test: ");
                    String testIP = sc.nextLine();

                    WorkStation start = graph.findNodeByIP(testIP);

                    if (start == null) {
                        System.out.println("Node not found!");
                    } else {
                        bfs.bfsRead(start, graph);
                        System.out.println("----------------------------------------");
                    }
                    break;

                case 3:
                    System.out.println("Program terminated.");
                    System.out.println("----------------------------------------");
                    return;

                default:
                    System.out.println("Invalid choice!");
                    System.out.println("----------------------------------------");
            }
        }
    }
}
