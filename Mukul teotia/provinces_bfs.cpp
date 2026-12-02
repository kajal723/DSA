class Solution
{
public:
  void bfs(int v, vector<vector<int>> &isConnected, vector<bool> &vis)
  {
    queue<int> q;
    q.push(v);
    vis[v] = true;
    while (!q.empty())
    {
      int curr = q.front();
      q.pop();
      for (int i = 0; i < isConnected.size(); i++)
      {
        if (vis[i] == false && isConnected[curr][i] == 1)
        {
          vis[i] = true;
          q.push(i);
        }
      }
    }
  }
  int findCircleNum(vector<vector<int>> &isConnected)
  {
    vector<bool> vis(isConnected.size(), false);
    int cnt = 0;
    for (int i = 0; i < isConnected.size(); i++)
    {
      if (!vis[i])
      {
        bfs(i, isConnected, vis);
        cnt++;
      }
    }
    return cnt;
  }
};
