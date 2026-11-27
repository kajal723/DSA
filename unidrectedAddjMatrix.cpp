#include <iostream>
#include <vector>
using namespace std;
int main() {
    int n;
    int e;
    cout << "Enter vertice and edge ";
    cin >> n ;
    cin>>e;
    int adj[100][100] = {0};
    cout << "Enter edge";
    for(int i=0;i<e;i++) {
        int u;
        int v;
        cin >> u;
        cin>>v;
        adj[u][v] = 1;
        adj[v][u]= 1;
    }
    for(int i= 0;i< n;i++) {
        for(int j =0;j< n;j++) {
            cout <<adj[i][j] << " ";
        }
        cout << endl;
    }
    return 0;
}
