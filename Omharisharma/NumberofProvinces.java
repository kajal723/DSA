import java.util.*;
class NumberofProvinces {
    void bfs(int node, int[][] grid) {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        grid[node][node] = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int j = 0; j < grid.length; j++) {
                if (grid[curr][j] == 1) {
                    grid[curr][j] = 0;
                    q.add(j);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int ans = 0;
        for (int i = 0; i < isConnected.length; i++) {
            if (isConnected[i][i] == 1) {
                ans++;
                bfs(i, isConnected);
            }
        }
        return ans;
    }
}
