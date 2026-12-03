public class Number_of_enclaves {
    public void DFS(int r, int c, int[][] grid, int[][] visited) {
        int n = grid.length;
        int m = grid[0].length;
        visited[r][c] = 1;

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];

            if (nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc] == 0 && grid[nr][nc] == 1) {
                DFS(nr, nc, grid, visited);
            }
        }
    }

    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];

        for (int j = 0; j < m; j++) {
            if (visited[0][j] == 0 && grid[0][j] == 1) {
                DFS(0, j, grid, visited);
            }
            if (visited[n - 1][j] == 0 && grid[n - 1][j] == 1) {
                DFS(n - 1, j, grid, visited);
            }
        }

        for (int i = 0; i < n; i++) {
            if (visited[i][0] == 0 && grid[i][0] == 1) {
                DFS(i, 0, grid, visited);
            }
            if (visited[i][m - 1] == 0 && grid[i][m - 1] == 1) {
                DFS(i, m - 1, grid, visited);
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 1) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
