import java.util.*;
public class no_of_distinct_islands {
    void dfs(int[][] grid, int r, int c, int startRow, int startCol,
             boolean[][] vis, ArrayList<String> list) {

        vis[r][c] = true;

        list.add((r - startRow) + " " + (c - startCol));

        int[] x = {1, -1, 0, 0};
        int[] y = {0, 0, 1, -1};

        for (int k = 0; k < 4; k++) {

            int nr = r + x[k];
            int nc = c + y[k];

            if (nr >= 0 && nr < grid.length &&
                nc >= 0 && nc < grid[0].length &&
                grid[nr][nc] == 1 && !vis[nr][nc]) {

                dfs(grid, nr, nc, startRow, startCol, vis, list);
            }
        }
    }

    int countDistinctIslands(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        Set<ArrayList<String>> islands = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1 && !vis[i][j]) {

                    ArrayList<String> list = new ArrayList<>();

                    dfs(grid, i, j, i, j, vis, list);

                    islands.add(list);
                }
            }
        }

        return islands.size();
    }
}

