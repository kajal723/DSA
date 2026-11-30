import java.util.*;
class NumberofDistinctIslands {
    HashSet<String> set = new HashSet<>();
    String dfs(int i, int j, char move, char[][] grid) {
        if (i < 0 || j < 0 ||
            i >= grid.length || j >= grid[0].length ||
            grid[i][j] == 'W') {
            return "";
        }
        grid[i][j] = 'W';
        String s = "" + move;
        s += dfs(i + 1, j, 'd', grid);
        s += dfs(i - 1, j, 'u', grid);
        s += dfs(i, j + 1, 'r', grid);
        s += dfs(i, j - 1, 'l', grid);
        s+="b";
        return s;
    }

    public int countDistinctIslands(char[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'L') {
                    String s = dfs(i, j, 's', grid);
                    set.add(s);
                }
            }
        }
        return set.size();
    }
}