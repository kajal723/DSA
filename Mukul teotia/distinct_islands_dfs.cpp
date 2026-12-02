class Solution
{
public:
  void DFS(int r, int c, int startRow, int startCol, vector<vector<char>> &grid, vector<vector<int>> &visited, vector<pair<int, int>> &res)
  {
    int n = grid.size();
    int m = grid[0].size();
    visited[r][c] = 1;
    res.push_back({r - startRow, c - startCol});

    int dr[] = {-1, 0, 1, 0};
    int dc[] = {0, 1, 0, -1};

    for (int i = 0; i < 4; i++)
    {
      int nr = r + dr[i];
      int nc = c + dc[i];
      if (nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc] == 0 && grid[nr][nc] == 'L')
      {
        DFS(nr, nc, startRow, startCol, grid, visited, res);
      }
    }
  }

  int countDistinctIslands(vector<vector<char>> &grid)
  {
    int n = grid.size();
    int m = grid[0].size();
    vector<vector<int>> visited(n, vector<int>(m, 0));
    set<vector<pair<int, int>>> st;

    for (int i = 0; i < n; i++)
    {
      for (int j = 0; j < m; j++)
      {
        if (visited[i][j] == 0 && grid[i][j] == 'L')
        {
          vector<pair<int, int>> res;
          DFS(i, j, i, j, grid, visited, res);
          st.insert(res);
        }
      }
    }

    return st.size();
  }
};
