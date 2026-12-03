
import java.util.*;

public class WithoutRecursionDfs {
    

    public static void dfs(int start, ArrayList<ArrayList<Integer>> adj, int V) {
        boolean[] visited = new boolean[V];
        Stack<Integer> st = new Stack<>();

        st.push(start);

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!visited[node]) {
                System.out.print(node + " ");
                visited[node] = true;
            }

            for (int i = adj.get(node).size() - 1; i >= 0; i--) {
                int neighbour = adj.get(node).get(i);

                if (!visited[neighbour]) {
                    st.push(neighbour);
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);

        dfs(0, adj, V);
    }
}
