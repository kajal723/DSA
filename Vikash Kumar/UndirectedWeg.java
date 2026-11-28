
import java.util.*;
class UndirectedWeg{
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int n = sc.nextInt();
  int m = sc.nextInt();
  int[][] mat = new int[n][n];
  ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

  for(int i=0;i<n;i++) {
   adj.add(new ArrayList<>());
   Arrays.fill(mat[i],-1);
   mat[i][i] = 0;
  }

  for(int i=0;i<m;i++) {
   int u = sc.nextInt();
   int v = sc.nextInt();6+
   int w = sc.nextInt();
   mat[u][v] = w;
   mat[v][u] = w;
   adj.get(u).add(new int[]{v,w});
   adj.get(v).add(new int[]{u,w});
  }

  System.out.println("Matrix");
  for(int i=0;i<n;i++) {
   for(int j=0;j<n;j++) {
    System.out.print(mat[i][j]+" ");
   }
   System.out.println();
  }

  System.out.println("List");
  for(int i=0;i<n;i++) {
   System.out.println(Arrays.deepToString(adj.get(i).toArray()));
  }
 }
}
