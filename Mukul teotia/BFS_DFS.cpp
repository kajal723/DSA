#include <iostream>
#include <vector>
#include <queue>
#include <stack>
using namespace std;

class Graph
{
public:
  int n;
  vector<vector<int>> adj;
  Graph(int n)
  {
    this->n = n;
    adj.resize(n + 1);
  }
  Graph(int n, vector<pair<int, int>> &edges)
  {
    this->n = n;
    adj.resize(n + 1);
    for (auto edge : edges)
    {
      addEdge(edge.first, edge.second);
    }
  }
  void addEdge(int u, int v)
  {
    adj[u].push_back(v);
    adj[v].push_back(u);
  }
  void printAdj()
  {
    for (int i = 0; i <= n; i++)
    {
      cout << i << "--";
      for (int j : adj[i])
      {
        cout << j << " ";
      }
      cout << endl;
    }
  }
  void BFS(int start, vector<int> &ans)
  {
    queue<int> q;
    vector<int> visited(n + 1, 0);
    q.push(start);
    visited[start] = 1;
    while (!q.empty())
    {
      int node = q.front();
      q.pop();
      ans.push_back(node);
      for (int it : adj[node])
      {
        if (visited[it] == 0)
        {
          visited[it] = 1;
          q.push(it);
        }
      }
    }
  }
  void DFS(int start, vector<int> &res, vector<int> &visited)
  {
    visited[start] = 1;
    res.push_back(start);
    for (auto i : adj[start])
    {
      if (!visited[i] == 1)
      {
        DFS(i, res, visited);
      }
    }
  }
  void DFS_without_recursion(int start, vector<int> &res, vector<int> &visited)
  {
    stack<int> st;
    st.push(start);

    while (!st.empty())
    {
      int node = st.top();
      st.pop();
      if (!visited[node])
      {
        visited[node] = 1;
        res.push_back(node);
        for (int i = adj[node].size() - 1; i >= 0; i--)
        {
          int n = adj[node][i];
          if (!visited[n])
          {
            st.push(n);
          }
        }
      }
    }
  }
};

int main()
{
  vector<int> ans;
  vector<pair<int, int>> edges = {
      {1, 6},
      {1, 2},
      {6, 5},
      {6, 3},
      {2, 5},
      {3, 7},
      {2, 3},
      {4, 8},
      {5, 9},
      {4, 5},
      {3, 4},
      {5, 6},
      {8, 9},
  };
  Graph graph1(9, edges);
  // graph1.addEdge(1,2);
  // graph1.addEdge(1,3);
  // graph1.addEdge(2,4);
  // graph1.addEdge(2,5);
  // graph1.addEdge(5,6);
  // graph1.addEdge(5,7);
  // graph1.addEdge(3,8);

  // graph1.printAdj();
  vector<int> visited(10, 0);
  graph1.DFS(1, ans, visited);
  for (int n : ans)
  {
    cout << n << " ";
  }

  return 0;
}