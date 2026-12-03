import java.util.*;

public class LabyrinthPath {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] grid = new char[n][m];
        int sr = -1, scStart = -1;
        int er = -1, ec = -1;

        for (int i = 0; i < n; i++) {
            String row = sc.next();
            grid[i] = row.toCharArray();
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'A') {
                    sr = i;
                    scStart = j;
                } else if (grid[i][j] == 'B') {
                    er = i;
                    ec = j;
                }
            }
        }

        int[][] visited = new int[n][m];
        char[][] dir = new char[n][m];

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sr, scStart});
        visited[sr][scStart] = 1;

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        char[] mv = {'U', 'R', 'D', 'L'};

        boolean ok = false;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            if (r == er && c == ec) {
                ok = true;
                break;
            }

            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc] == 0 && grid[nr][nc] != '#') {
                    visited[nr][nc] = 1;
                    dir[nr][nc] = mv[i];
                    q.add(new int[]{nr, nc});
                }
            }
        }

        if (!ok) {
            System.out.println("NO");
        } else {
            StringBuilder ans = new StringBuilder();
            int r = er;
            int c = ec;

            while (r != sr || c != scStart) {
                char d = dir[r][c];
                ans.append(d);

                if (d == 'U') r++;
                else if (d == 'D') r--;
                else if (d == 'L') c++;
                else if (d == 'R') c--;
            }

            ans.reverse();
            System.out.println("YES");
            System.out.println(ans.length());
            System.out.println(ans.toString());
        }
        sc.close();
    }
}
