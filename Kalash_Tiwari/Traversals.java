import java.util.*;

public class Traversals {
    static class Graph {
        public int n;
        public List<List<Integer>> adj;

        public Graph(int n) {
            this.n = n;
            adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public Graph(int n, int[][] edges) {
            this(n);
            for (int[] edge : edges) {
                addEdge(edge[0], edge[1]);
            }
        }

        public void addEdge(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        public void printAdj() {
            for (int i = 0; i <= n; i++) {
                System.out.print(i + "--");
                for (int j : adj.get(i)) {
                    System.out.print(j + " ");
                }
                System.out.println();
            }
        }

        public void BFS(int start, List<Integer> ans) {
            Queue<Integer> q = new LinkedList<>();
            int[] visited = new int[n + 1];
            q.add(start);
            visited[start] = 1;
            while (!q.isEmpty()) {
                int node = q.poll();
                ans.add(node);
                for (int it : adj.get(node)) {
                    if (visited[it] == 0) {
                        visited[it] = 1;
                        q.add(it);
                    }
                }
            }
        }

        public void DFS(int start, List<Integer> res, int[] visited) {
            visited[start] = 1;
            res.add(start);
            for (int i : adj.get(start)) {
                if (visited[i] != 1) {
                    DFS(i, res, visited);
                }
            }
        }

        public void DFS_without_recursion(int start, List<Integer> res, int[] visited) {
            Stack<Integer> st = new Stack<>();
            st.push(start);

            while (!st.isEmpty()) {
                int node = st.pop();
                if (visited[node] == 0) {
                    visited[node] = 1;
                    res.add(node);
                    for (int i = adj.get(node).size() - 1; i >= 0; i--) {
                        int neighbor = adj.get(node).get(i);
                        if (visited[neighbor] == 0) {
                            st.push(neighbor);
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        List<Integer> ans = new ArrayList<>();
        int[][] edges = {
            {1, 6}, {1, 2}, {6, 5}, {6, 3}, {2, 5}, {3, 7},
            {2, 3}, {4, 8}, {5, 9}, {4, 5}, {3, 4}, {5, 6}, {8, 9}
        };
        Graph graph1 = new Graph(9, edges);

        int[] visited = new int[10];
        graph1.DFS(1, ans, visited);
        for (int n : ans) {
            System.out.print(n + " ");
        }
    }
}
