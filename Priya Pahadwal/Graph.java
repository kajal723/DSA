
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Graph{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of vertices (N) and edges (E)
        System.out.print("Enter number of vertices (N): ");
        int n = sc.nextInt();
        System.out.print("Enter number of edges (E): ");
        int e = sc.nextInt();

        // 1. Initialize Adjacency Matrix (N x N)
        int[][] adjMatrix = new int[n][n];

        // 2. Initialize Adjacency List (Array of ArrayLists)
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        // Input edges (0-based indexing)
        System.out.println("Enter " + e + " edges (u v):");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            // Update Adjacency Matrix (undirected -> symmetric)
            adjMatrix[u][v] = 1;
            adjMatrix[v][u] = 1;

            // Update Adjacency List (undirected -> add both ways)
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        // --- Print Adjacency Matrix ---
        System.out.println("\n1. Adjacency Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }

        // --- Print Adjacency List ---
        System.out.println("\n2. Adjacency List:");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
            for (int neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}