//undirected and unweighted graph adjacency list representation
import java.util.*;

public class adjacencylist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create list for every vertex
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Input edges
        for(int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Print adjacency list
        for(int i = 0; i < n; i++) {

            System.out.print(i + " -> ");

            for(int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}