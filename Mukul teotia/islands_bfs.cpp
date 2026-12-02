class Solution
{
public:
  void bfs(int i, int j, vector<vector<char>> &grid, vector<vector<bool>> &vis)
  {
    queue<pair<int, int>> q;
    q.push({i, j});
    vis[i][j] = true;
    int dirs[4][2] = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
    while (!q.empty())
    {
      auto curr = q.front();
      q.pop();
      for (auto &d : dirs)
      {
        int ni = curr.first + d[0];
        int nj = curr.second + d[1];
        if (ni >= 0 && nj >= 0 && ni < grid.size() && nj < grid[ni].size() && grid[ni][nj] == '1' && !vis[ni][nj])
        {
          vis[ni][nj] = true;
          q.push({ni, nj});
        }
      }
    }
  }
  int numIslands(vector<vector<char>> &grid)
  {
    vector<vector<bool>> vis(grid.size(), vector<bool>(grid[0].size(), false));
    int cnt = 0;
    for (int i = 0; i < grid.size(); i++)
    {
      for (int j = 0; j < grid[i].size(); j++)
      {
        if (grid[i][j] == '1' && !vis[i][j])
        {
          bfs(i, j, grid, vis);
          cnt++;
        }
      }
    }
    return cnt;
  }
};
