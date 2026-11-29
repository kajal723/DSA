//directed aand unweighted graph adjacency matrix representation
import java.util.Scanner;

public class adjmatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        int[][] adj = new int[n][n];

        // Input edges
        for(int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            adj[u][v] = 1;
        }

        // Print matrix
        for(int i = 0; i < n; i++) {

            for(int j = 0; j < n; j++) {
                System.out.print(adj[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
