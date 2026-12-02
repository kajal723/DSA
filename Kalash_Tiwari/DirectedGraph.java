import java.util.*;

public class DirectedGraph {
    static class Graph {
        int n;
        List<List<Integer>> adjList;
        int[][] adjMatrix;

        public Graph(int n) {
            this.n = n;
            adjList = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adjList.add(new ArrayList<>());
            }
            adjMatrix = new int[n + 1][n + 1];
        }

        public Graph(int n, List<int[]> edges) {
            this(n);
            for (int[] edge : edges) {
                addEdge(edge[0], edge[1]);
            }
        }

        public void addEdge(int u, int v) {
            adjList.get(u).add(v);
            // adjList.get(v).add(u);

            adjMatrix[u][v] = 1;
            // adjMatrix[v][u] = 1;
        }

        public void printAdjList() {
            System.out.println("\nAdjacency List:");
            for (int i = 0; i <= n; i++) {
                System.out.print(i + " --> ");
                for (int j : adjList.get(i)) {
                    System.out.print(j + ", ");
                }
                System.out.println();
            }
        }

        public void printAdjMatrix() {
            System.out.println("\nAdjacency Matrix:");
            for (int i = 0; i <= n; i++) {
                for (int j = 0; j <= n; j++) {
                    System.out.print(adjMatrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of vert and edges space separated:");
        int vert = sc.nextInt();
        int edge = sc.nextInt();

        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < edge; i++) {
            System.out.println("Enter " + (i + 1) + "th u-v pair:");
            int f = sc.nextInt();
            int s = sc.nextInt();
            edges.add(new int[]{f, s});
        }

        Graph g = new Graph(vert, edges);
        g.printAdjList();
        g.printAdjMatrix();
        sc.close();
    }
}
