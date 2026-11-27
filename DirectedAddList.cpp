#include <bits/stdc++.h>
using namespace std;
int main() {
    int n;
    int e;
    cin >> n;
    cin>>e;
    vector<vector<int>> adj(n);
    for (int i= 0;i<e;i++) {
        int u;
        int v;
        cin >> u ;
        cin>> v;
        adj[u].push_back(v);
    }
    for (int i=0; i<n;i++) {
        cout <<i<< "-";
        for (int j = 0;j< adj[i].size();j++) {
            cout <<adj[i][j] << " ";
        }
        cout << "\n";
    }
    return 0;
}
