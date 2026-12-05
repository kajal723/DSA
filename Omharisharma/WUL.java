import java.util.*;

public class WUL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < e; i++) {
            System.out.print("Enter edge and weight: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int w = sc.nextInt();
            adj.get(a).add(new int[]{b, w});
            adj.get(b).add(new int[]{a, w});
        }
        System.out.println("The adjacency list is:");
        for (int i = 0; i < v; i++) {
            System.out.print("Vertex " + i + ": ");
            for (int j = 0; j < adj.get(i).size(); j++) {
                int[] edge = adj.get(i).get(j);
                System.out.print("(" + edge[0] + ", " + edge[1] + ") ");
            }
            System.out.println();
        }
    }
}
