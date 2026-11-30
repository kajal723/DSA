import java.util.*;
public class BFS {
    static ArrayList<Integer> result = new ArrayList<>();
    static int[] vis;
    static void bfs(int start, ArrayList<ArrayList<Integer>> list) {
        Queue<Integer> q = new LinkedList<>();
        vis[start] = 1;
        q.add(start);
        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);
            for (int i = 0; i < list.get(node).size(); i++) {
                int neighbor = list.get(node).get(i);
                if (vis[neighbor] == 0) {
                    vis[neighbor] = 1;
                    q.add(neighbor);
                }
            }
        }
    }
    public static void main(String[] args) {
        int v = 5;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            list.add(new ArrayList<>());
        }
        vis = new int[v];
        list.get(0).add(1);
        list.get(1).add(0);
        list.get(1).add(2);
        list.get(2).add(1);
        list.get(2).add(3);
        list.get(3).add(2);
        list.get(3).add(4);
        list.get(4).add(3);
        for (int i = 0; i < v; i++) {
            if (vis[i] == 0) {
                bfs(i, list);
            }
        }
        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i) + " ");
        }
    }
}
