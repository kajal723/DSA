#include <iostream>
#include <vector>
#include <queue>
#include <algorithm>
using namespace std;

int main()
{
  int n, m;
  cin >> n >> m;

  vector<string> grid(n);
  int sr = -1, sc = -1;
  int er = -1, ec = -1;

  for (int i = 0; i < n; i++)
  {
    cin >> grid[i];
    for (int j = 0; j < m; j++)
    {
      if (grid[i][j] == 'A')
      {
        sr = i;
        sc = j;
      }
      else if (grid[i][j] == 'B')
      {
        er = i;
        ec = j;
      }
    }
  }

  vector<vector<int>> visited(n, vector<int>(m, 0));
  vector<vector<char>> dir(n, vector<char>(m, 0));

  queue<pair<int, int>> q;
  q.push({sr, sc});
  visited[sr][sc] = 1;

  int dr[] = {-1, 0, 1, 0};
  int dc[] = {0, 1, 0, -1};
  char mv[] = {'U', 'R', 'D', 'L'};

  bool ok = false;

  while (!q.empty())
  {
    auto [r, c] = q.front();
    q.pop();

    if (r == er && c == ec)
    {
      ok = true;
      break;
    }

    for (int i = 0; i < 4; i++)
    {
      int nr = r + dr[i];
      int nc = c + dc[i];

      if (nr >= 0 && nr < n && nc >= 0 && nc < m && visited[nr][nc] == 0 && grid[nr][nc] != '#')
      {
        visited[nr][nc] = 1;
        dir[nr][nc] = mv[i];
        q.push({nr, nc});
      }
    }
  }

  if (!ok)
  {
    cout << "NO" << endl;
  }
  else
  {
    string ans = "";
    int r = er;
    int c = ec;

    while (r != sr || c != sc)
    {
      char d = dir[r][c];
      ans.push_back(d);

      if (d == 'U')
        r++;
      else if (d == 'D')
        r--;
      else if (d == 'L')
        c++;
      else if (d == 'R')
        c--;
    }

    reverse(ans.begin(), ans.end());
    cout << "YES" << endl;
    cout << ans.size() << endl;
    cout << ans << endl;
  }

  return 0;
}
