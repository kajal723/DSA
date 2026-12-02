import java.util.*;

public class NumberOfIslands {
    public void bfs(int i, int j, char[][] grid, boolean[][] vis) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{i, j});
        vis[i][j] = true;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            for (int[] d : dirs) {
                int ni = curr[0] + d[0];
                int nj = curr[1] + d[1];
                if (ni >= 0 && nj >= 0 && ni < grid.length && nj < grid[ni].length && grid[ni][nj] == '1' && !vis[ni][nj]) {
                    vis[ni][nj] = true;
                    q.add(new int[]{ni, nj});
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        int cnt = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    bfs(i, j, grid, vis);
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
