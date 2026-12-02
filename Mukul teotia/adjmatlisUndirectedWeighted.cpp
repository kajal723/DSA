#include <iostream>
#include <vector>

using namespace std;

class Graph
{
  int n;
  vector<vector<pair<int, int>>> adjList;
  vector<vector<int>> adjMatrix;

public:
  Graph(int n)
  {
    this->n = n;
    adjList.resize(n + 1);
    adjMatrix.assign(n + 1, vector<int>(n + 1, 0));
  }

  Graph(int n, const vector<pair<pair<int, int>, int>> &edges)
  {
    this->n = n;
    adjList.resize(n + 1);
    adjMatrix.assign(n + 1, vector<int>(n + 1, 0));
    for (const auto &edge : edges)
    {
      addEdge(edge.first.first, edge.first.second, edge.second);
    }
  }

  void addEdge(int u, int v, int w)
  {
    adjList[u].push_back({v, w});
    adjList[v].push_back({u, w});

    adjMatrix[u][v] = w;
    adjMatrix[v][u] = w;
  }

  void printAdjList()
  {
    cout << "\nAdjacency List:\n";
    for (int i = 0; i <= n; i++)
    {
      cout << i << " --> ";
      for (auto &j : adjList[i])
      {
        cout << "(" << j.first << ", " << j.second << ")";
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

  vector<pair<pair<int, int>, int>> edges;
  for (int i = 0; i < edge; i++)
  {
    cout << "Enter " << i + 1 << "th u-v pair along with the weight:\n";
    int f, s, w;
    cin >> f >> s >> w;
    edges.push_back({{f, s}, w});
  }

  Graph g(vert, edges);
  g.printAdjList();
  g.printAdjMatrix();

  return 0;
}
