//undirected and unweighted graph adjacency matrix representation
import java.util.Scanner;

public class adjacency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // vertices
        int e = sc.nextInt(); // edges

        int[][] adj = new int[n][n];

        // Input edges
        for(int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            adj[u][v] = 1;
            adj[v][u] = 1;
        }

        // Print adjacency matrix
        for(int i = 0; i < n; i++) {

            for(int j = 0; j < n; j++) {
                System.out.print(adj[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
