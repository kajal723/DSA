 import java.util.*;
 class adjListandMatrix {
    public static void main(String[] args) {
        int v = 5;
        int edges[][] = {
            {0, 1},
            {0, 2},
            {1, 3},
            {1, 4},
            {2, 4}
        };
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        for (int e[] : edges) {
            int u = e[0];
            int w = e[1];
            adj.get(u).add(w);
            adj.get(w).add(u);
        }
        System.out.println("Adjacency List:");
        for (int i = 0; i < v; i++) {
            System.out.println(i + " -> " + adj.get(i));
        }
        int matrix[][] = new int[v][v];
        for (int e[] : edges) {
            int u = e[0];
            int w = e[1];
            matrix[u][w] = 1;
            matrix[w][u] = 1;
        }

        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}