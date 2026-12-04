class Solution {
    boolean dfs(int i, int[] vis, int[] par,ArrayList<ArrayList<Integer>> adj) {
        vis[i] = 1;
        for (int n : adj.get(i)) {
            if (vis[n] == 0) {
                par[n] = i;
                if (dfs(n, vis, par, adj))
                    return true;
            }
            else {
                if (n != par[i])
                    return true;
            }
        }
        return false;
    }

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] vis = new int[n];
        int[] par = new int[n];
        Arrays.fill(par, -1);
        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                if (dfs(i, vis, par, adj))
                    return true;
            }
        }
        return false;
    }
}
