
class Solution {

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                provinces++;
                bfs(i, isConnected, visited);
            }
        }

        return provinces;
    }

    public void bfs(int node, int[][] isConnected, boolean[] visited) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(node);
        visited[node] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            for (int i = 0; i < isConnected.length; i++) {
                if (isConnected[curr][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue.offer(i);
                }
            }
        }
    }
}