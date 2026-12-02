import java.util.*;

public class Number_of_provinces {
    public void bfs(int v, int[][] isConnected, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(v);
        vis[v] = true;
        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int i = 0; i < isConnected.length; i++) {
                if (!vis[i] && isConnected[curr][i] == 1) {
                    vis[i] = true;
                    q.add(i);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        boolean[] vis = new boolean[isConnected.length];
        int cnt = 0;
        for (int i = 0; i < isConnected.length; i++) {
            if (!vis[i]) {
                bfs(i, isConnected, vis);
                cnt++;
            }
        }
        return cnt;
    }
}
