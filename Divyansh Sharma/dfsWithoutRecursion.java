import java.util.*;
class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();
        boolean visited[] = new boolean[v];
        Stack<Integer> st = new Stack<>();

        st.push(0);
        while (!st.isEmpty()) {
            int curr = st.pop();

            if (!visited[curr]) {
                visited[curr] = true;
                ans.add(curr);

                for (int i : adj.get(curr)) {
                    if (!visited[i]) {
                        st.push(i);
                    }
                }
            }
        }
        return ans;
    }
}