
import java.util.*;

public class labyrinth{

    static boolean isValid(int x, int y, int n, int m,
                           char[][] grid, int[][] visited) {

        return x >= 0 && x < n &&
               y >= 0 && y < m &&
               grid[x][y] != '#' &&
               visited[x][y] == 0;
    }

    static void backtrack(int x, int y, char[][] steps,
                          Stack<Character> ans) {

        if (steps[x][y] == 'X')
            return;

        char ch = steps[x][y];
        ans.push(ch);

        if (ch == 'U')
            backtrack(x + 1, y, steps, ans);

        else if (ch == 'D')
            backtrack(x - 1, y, steps, ans);

        else if (ch == 'L')
            backtrack(x, y + 1, steps, ans);

        else if (ch == 'R')
            backtrack(x, y - 1, steps, ans);
    }

    static boolean bfs(int startX, int startY, int n, int m,
                       char[][] grid, int[][] visited,
                       char[][] steps, Stack<Character> ans) {

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{startX, startY});

        visited[startX][startY] = 1;
        steps[startX][startY] = 'X';

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int x = curr[0];
            int y = curr[1];

            if (grid[x][y] == 'B') {
                backtrack(x, y, steps, ans);
                return true;
            }

            // Up
            if (isValid(x - 1, y, n, m, grid, visited)) {
                visited[x - 1][y] = 1;
                steps[x - 1][y] = 'U';
                q.add(new int[]{x - 1, y});
            }

            // Right
            if (isValid(x, y + 1, n, m, grid, visited)) {
                visited[x][y + 1] = 1;
                steps[x][y + 1] = 'R';
                q.add(new int[]{x, y + 1});
            }

            // Down
            if (isValid(x + 1, y, n, m, grid, visited)) {
                visited[x + 1][y] = 1;
                steps[x + 1][y] = 'D';
                q.add(new int[]{x + 1, y});
            }

            // Left
            if (isValid(x, y - 1, n, m, grid, visited)) {
                visited[x][y - 1] = 1;
                steps[x][y - 1] = 'L';
                q.add(new int[]{x, y - 1});
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] grid = new char[n][m];

        for (int i = 0; i < n; i++) {
            grid[i] = sc.next().toCharArray();
        }

        int[][] visited = new int[n][m];
        char[][] steps = new char[n][m];

        Stack<Character> ans = new Stack<>();

        int startX = -1;
        int startY = -1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 'A') {
                    startX = i;
                    startY = j;
                }
            }
        }

        if (bfs(startX, startY, n, m,
                grid, visited, steps, ans)) {

            System.out.println("YES");
            System.out.println(ans.size());

            while (!ans.isEmpty()) {
                System.out.print(ans.pop());
            }

            System.out.println();
        }
        else {
            System.out.println("NO");
        }
    }
}
