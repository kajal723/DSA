#include <iostream>
#include <vector>

using namespace std;

class Graph
{
  int n;
  vector<vector<int>> adjList;
  vector<vector<int>> adjMatrix;

public:
  Graph(int n)
  {
    this->n = n;
    adjList.resize(n + 1);
    adjMatrix.assign(n + 1, vector<int>(n + 1, 0));
  }

  Graph(int n, const vector<pair<int, int>> &edges)
  {
    this->n = n;
    adjList.resize(n + 1);
    adjMatrix.assign(n + 1, vector<int>(n + 1, 0));
    for (const auto &edge : edges)
    {
      addEdge(edge.first, edge.second);
    }
  }

  void addEdge(int u, int v)
  {
    adjList[u].push_back(v);
    // adjList[v].push_back(u);

    adjMatrix[u][v] = 1;
    // adjMatrix[v][u] = 1;
  }

  void printAdjList()
  {
    cout << "\nAdjacency List:\n";
    for (int i = 0; i <= n; i++)
    {
      cout << i << " --> ";
      for (int j : adjList[i])
      {
        cout << j << ", ";
      }
      cout << endl;
    }
  }

  void printAdjMatrix()
  {
    cout << "\nAdjacency Matrix:\n";
    for (int i = 0; i <= n; i++)
    {
      for (int j = 0; j <= n; j++)
      {
        cout << adjMatrix[i][j] << " ";
      }
      cout << endl;
    }
  }
};

int main()
{
  int vert, edge;
  cout << "Enter number of vert and edges space separated:\n";
  cin >> vert >> edge;

  vector<pair<int, int>> edges;
  for (int i = 0; i < edge; i++)
  {
    cout << "Enter " << i + 1 << "th u-v pair:\n";
    int f, s;
    cin >> f >> s;
    edges.push_back({f, s});
  }

  Graph g(vert, edges);
  g.printAdjList();
  g.printAdjMatrix();

  return 0;
}
