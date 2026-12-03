import java.util.*;

public class Wtd_UndirectedGraph {
    static class Graph {
        int n;
        List<List<int[]>> adjList;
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
                addEdge(edge[0], edge[1], edge[2]);
            }
        }

        public void addEdge(int u, int v, int w) {
            adjList.get(u).add(new int[]{v, w});
            adjList.get(v).add(new int[]{u, w});

            adjMatrix[u][v] = w;
            adjMatrix[v][u] = w;
        }

        public void printAdjList() {
            System.out.println("\nAdjacency List:");
            for (int i = 0; i <= n; i++) {
                System.out.print(i + " --> ");
                for (int[] j : adjList.get(i)) {
                    System.out.print("(" + j[0] + ", " + j[1] + ")");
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
            System.out.println("Enter " + (i + 1) + "th u-v pair along with the weight:");
            int f = sc.nextInt();
            int s = sc.nextInt();
            int w = sc.nextInt();
            edges.add(new int[]{f, s, w});
        }

        Graph g = new Graph(vert, edges);
        g.printAdjList();
        g.printAdjMatrix();
        sc.close();
    }
}
