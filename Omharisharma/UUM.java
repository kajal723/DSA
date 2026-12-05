import java.util.*;
public class UUM {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.println("Enter the number of edges: ");
        int e=sc.nextInt();
        int[][] adj =new int[v][v];
        for(int i=0;i<e;i++){
            System.out.println("Enter the edge: ");
            int a=sc.nextInt();
            int b=sc.nextInt();
            adj[a][b]=1;
            adj[b][a]=1;
        }
        System.out.println("The adjacency matrix is: ");
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                System.out.print(adj[i][j]+" ");
            }
            System.out.println();
        }
    }
}
