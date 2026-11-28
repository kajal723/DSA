import java.util.*;
class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();
        boolean visited[] = new boolean[v];

        func(0, visited, adj, ans);
        return ans;
    }

    void func(int curr, boolean visited[], ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> ans) {
        visited[curr] = true;
        ans.add(curr);

        for (int i : adj.get(curr)) {
            if (!visited[i]) {
                func(i, visited, adj, ans);
            }
        }
    }
}