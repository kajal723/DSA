import java.util.*;

public class CountDistinctIslands {
    public void DFS(int r, int c, int startRow, int startCol, char[][] grid, int[][] visited, List<String> res) {
        int n = grid.length;
        int m = grid[0].length;
        visited[r][c] = 1;
        res.add((r - startRow) + "," + (c - startCol));

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            if (nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc] == 0 && grid[nr][nc] == 'L') {
                DFS(nr, nc, startRow, startCol, grid, visited, res);
            }
        }
    }

    public int countDistinctIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];
        Set<List<String>> st = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 'L') {
                    List<String> res = new ArrayList<>();
                    DFS(i, j, i, j, grid, visited, res);
                    st.add(res);
                }
            }
        }

        return st.size();
    }
}
