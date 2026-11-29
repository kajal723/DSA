import java.util.*;
public class CountingRooms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        char[][] grid = new char[m][n];
        for (int i = 0; i < m; i++) {
            String si = sc.next();
            for (int j = 0; j < si.length(); j++) {
                if (si.charAt(j) == '#') {
                    grid[i][j] = '0';
                } else {
                    grid[i][j] = '1';
                }
            }
        }
        System.out.print(numIslands(grid));
    }
    static void bfs(int i, int j, char[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{i, j});
        grid[i][j] = '0';
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nr < grid.length &&
                    nc >= 0 && nc < grid[0].length &&
                    grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    q.add(new int[]{nr, nc});
                }
            }
        }
    }
    static int numIslands(char[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    ans++;
                    bfs(i, j, grid);
                }
            }
        }
        return ans;
    }
}