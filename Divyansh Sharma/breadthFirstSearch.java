import java.util.*;
class Main {
    static ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    static void bfs(int start, int n) {
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.offer(start);
        vis[start] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int i : adj.get(node)) {
                if (!vis[i]) {
                    vis[i] = true;
                    q.offer(i);
                }
            }
        }
    }
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);

        bfs(0, n);
    }
}