import java.util.*;
public class WUM {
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
            int c=sc.nextInt();
            adj[a][b]=c;
            adj[b][a]=c;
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
