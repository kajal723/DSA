//directed and unweighted graph adjacency list representation
import java.util.*;

public class adjlist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency lists
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Input edges
        for(int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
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
