import java.util.*;
class NumberofIslandsBFS {
    static void dfs(int i, int j, char[][] grid) {
        int[] dr = { 0, 0, 1, -1 };
        int[] dc = { 1, -1, 0, 0 };
        Queue<int[]> qe = new LinkedList<>();
        qe.add(new int[] { i, j });
        grid[i][j] = '0';
        while (!qe.isEmpty()) {
            int[] curr = qe.poll();
            int r = curr[0];
            int c = curr[1];
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && grid[nr][nc] == '1') {
                    qe.add(new int[] { nr, nc });
                    grid[nr][nc] = '0';
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    ans++;
                    dfs(i, j, grid);
                }
            }
        }
        return ans;
    }
}
