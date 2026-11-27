#include <bits/stdc++.h>
using namespace std;
int main() {
    int n;
    int e;
    cin>>n;
    cin>>e;
    vector<vector<int>> adj(n,vector<int>(n,0));
    for (int i=0;i<e;i++){
        int u;
        int v;
        cin >> u;
        cin>>v;
        adj[u][v] = 1;
        adj[v][u] = 1; 
    }
    for (int i=0;i<n;i++) {
        for (int j =0;j<n;j++) {
            cout << adj[i][j] << " ";
        }
        cout << "\n";
    }
    return 0;
}
