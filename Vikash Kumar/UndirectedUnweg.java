
import java.util.*;
class UndirectedUnweg{
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int n = sc.nextInt();
  int m = sc.nextInt();
  int[][] mat = new int[n][n];
  ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

  for(int i=0;i<n;i++) {
   adj.add(new ArrayList<>());
  }

  for(int i=0;i<m;i++) {
   int u = sc.nextInt();
   int v = sc.nextInt();
   mat[u][v] = 1;
   mat[v][u] = 1;
   adj.get(u).add(v);
   adj.get(v).add(u);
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
   System.out.println(adj.get(i));
  }
 }
}
