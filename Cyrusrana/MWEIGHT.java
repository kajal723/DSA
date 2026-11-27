package Cyrusrana;
import java.util.*;

class MWEIGHT {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int e=sc.nextInt();

        int[][] m = new int[n][n];

        for (int i=0;i<e;i++) {
            int u=sc.nextInt();
            int v=sc.nextInt();
            int w=sc.nextInt();

            m[u][v]=w;
            m[v][u]=w;
        }

        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}