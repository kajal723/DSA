public class enclaves_bfs {
    
    public int numEnclaves(int[][] grid) {

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if ((i == 0 || j == 0 || i == grid.length-1 || j == grid[0].length-1)
                    && grid[i][j] == 1) {

                    bfs(grid, i, j);
                }
            }
        }

        int sum = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                sum += grid[i][j];
            }
        }

        return sum;
    }

    public void bfs(int[][] grid, int i, int j) {

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{i, j});
        grid[i][j] = 0;

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int x = curr[0];
            int y = curr[1];

            for (int k = 0; k < 4; k++) {

                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && ny >= 0 &&
                    nx < grid.length && ny < grid[0].length &&
                    grid[nx][ny] == 1) {

                    grid[nx][ny] = 0;
                    q.add(new int[]{nx, ny});
                }
            }
        }
    }
}

