# Full Mesh Topology using Graph and BFS

## 📌 Project Overview
This project implements a **Full Mesh Topology** using **Graph data structure** in Java.  
In a full mesh network, **every node is directly connected to every other node**.  
The project allows users to add nodes with unique IP addresses and test connectivity using **Breadth First Search (BFS)**.

---

## 🎯 Objectives
- To implement a **graph-based full mesh topology**
- To ensure **unique IP addresses** for each node
- To perform **connection testing using BFS**
- To display connections **level-wise**
- To improve user interaction with validation and clear output

---

## 🛠️ Technologies Used
- **Language:** Java
- **Concepts:**
    - Graph (Adjacency List)
    - HashMap
    - LinkedList
    - Queue
    - Breadth First Search (BFS)

---

## 🗂️ Project Structure
```
FullMeshTopology/
│
├── WorkStation.java
├── FullMeshGraph.java
├── BFSReader.java
├── Main.java
└── README.md
```

---

## Step 5: Description of Files

### 5.1 WorkStation.java
- Represents a node in the network
- Contains:
    - Node name
    - IP address
- Acts as a **vertex** in the graph

---

### 5.2 FullMeshGraph.java
- Maintains the full mesh topology
- Uses adjacency list representation
- Responsibilities:
    - Add nodes
    - Automatically connect nodes
    - Validate unique node names
    - Validate unique IP addresses
    - Validate IPv4 format
    - Suggest available IP addresses

---

### 5.3 BFSReader.java
- Separate class for BFS traversal
- Contains method:
    - `bfsRead(WorkStation w)`
- Performs BFS traversal
- Displays nodes **level-wise**
- Level 0 represents the starting node

---

### 5.4 Main.java
- Menu-driven controller class
- Provides user options:
    1. Add Node
    2. Connection Test
    3. Exit
- Handles:
    - User input
    - Validation
    - Success messages
    - Separator lines

---

## Step 6: Algorithm

### 6.1 Algorithm to Add Node
1. Prompt user to enter node name
2. Check if node name already exists
3. If duplicate, ask for name again
4. Prompt user to enter IP address
5. Validate IPv4 format
6. Check for duplicate IP
7. If duplicate, suggest available IPs
8. Add node to graph
9. Automatically connect node to all existing nodes

---

### 6.2 Algorithm for Connection Test (BFS)
1. Prompt user to enter IP address
2. Find corresponding node
3. Perform BFS traversal
4. Display connected nodes level-wise
5. End traversal

---

## Step 7: How to Run the Project

### Step 7.1 Compile the Program
```bash
javac *.java
```
### Step 7.2: Run the Program
```
man.java
```

---

## Step 8: Sample Output

### 8.1 Adding a Node
```
Enter Node Name: PC1
Enter IP Address: 192.168.1.1
Node added successfully ✔. 
```
### 8.2 Connection Test
```
Enter IP Address for connection test: 192.168.1.1
Level 0 -> PC1 (192.168.1.1)
Level 1 -> PC2 (192.168.1.2)
Level 1 -> PC3 (192.168.1.3)
Connection test completed ✔.
```

---

## Step 9: Explanation of BFS Output

- **Level 0** → Starting node selected by the user
- **Level 1** → Nodes directly connected to the starting node

In a **full mesh topology**:
- All nodes are directly connected to each other
- Therefore, **no Level 2 exists**

---

## Step 10: Key Features

- Full mesh topology maintained automatically
- Unique node name validation
- Unique IP address validation
- IPv4 format validation
- Dynamic IP address suggestions
- BFS traversal with level-wise output
- Clear success indicators using tick marks
- Separator lines for better readability

---

## Step 11: Advantages

- Direct communication between all nodes
- No dependency on intermediate nodes
- Fast connection testing
- Simple and easy to understand
- Useful for learning graph traversal concepts

---

## Step 12: Limitations

- Number of connections increases rapidly as nodes increase
- High memory usage for large networks
- Not suitable for very large-scale networks

---

## Step 13: Applications

- Small computer networks
- Network simulation in laboratories
- Peer-to-peer communication systems
- Educational demonstrations of graph algorithms
- Network topology learning

---

## Step 14: Conclusion

The project successfully implements a **Full Mesh Topology** using graph representation and **BFS traversal** in Java.  
It strictly follows the given problem statement and demonstrates the practical application of **Data Structures and Algorithms** concepts.

---

## Step 15: Future Enhancements

- Support for other network topologies such as **Star, Ring, and Tree**
- Implementation of a **Graphical User Interface (GUI)**
- Automatic IP address assignment
- Persistent storage using files or databases
- Visualization of network connections


