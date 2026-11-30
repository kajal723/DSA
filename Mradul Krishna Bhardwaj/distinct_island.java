import java.util.*;
public class distinct_island {
    void dfs(int[][] grid, int row, int col, int startRow, int startCol,
             int[][] vis, ArrayList<String> list) {

        vis[row][col] = 1;

        list.add((row - startRow) + " " + (col - startCol));

        int[] r = {1, -1, 0, 0};
        int[] c = {0, 0, 1, -1};

        for (int k = 0; k < 4; k++) {

            int nr = row + r[k];
            int nc = col + c[k];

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

        int[][] vis = new int[n][m];

        Set<ArrayList<String>> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1 && vis[i][j] == 0) {

                    ArrayList<String> list = new ArrayList<>();

                    dfs(grid, i, j, i, j, vis, list);

                    set.add(list);
                }
            }
        }

        return set.size();
    }
}

