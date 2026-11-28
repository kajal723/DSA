class Solution {
    public int findCircleNum(int[][] isConnected) {
// code here
        int n = isConnected.length;
        boolean visited[] = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, visited, isConnected);
            }
        }
        return count;
    }

    void dfs(int curr, boolean visited[], int[][] adj) {
        visited[curr] = true;
        for (int i = 0; i < adj.length; i++) {
            if (adj[curr][i] == 1 && !visited[i]) {
                dfs(i, visited, adj);
            }
        }
    }
}