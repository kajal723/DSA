#include <iostream>
#include <vector>
using namespace std;
int main() {
    int n;
    int e;
    cout << "enter vertice and edge";
    cin >> n;
    cin >> e;
    vector<vector<int>> adj(n);
    cout << "Enter edge";
    for(int i= 0;i<e;i++) {
        int u;
        int v;
        cin >> u;
        cin >> v;
        adj[u].push_back(v);
        adj[v].push_back(u);
    }
    for(int i = 0; i < n; i++) {
        cout << i << " -";
        for(int j = 0; j < adj[i].size(); j++) {
            cout << adj[i][j] << " ";
        }
        cout << endl;
    }
    return 0;
}
