import java.util.*;
//Adjacency List for weighted directed graph
public class AdjListWeightedDirected {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        // Create adjacency list
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Input edges
        for(int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            adj.get(u).add(new int[]{v, w});
        }

        // Print adjacency list
        for(int i = 0; i < n; i++) {

            System.out.print(i + " -> ");

            for(int[] edge : adj.get(i)) {

                System.out.print(
                    "(" + edge[0] + "," + edge[1] + ") "
                );
            }

            System.out.println();
        }

        sc.close();
    }
}