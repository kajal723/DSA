// directed weighted graph - Adjacency List

import java.util.*;

class Graph8 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();
        ArrayList<ArrayList<String>> adj = new ArrayList<>();
        for(int i = 0 ; i<n ;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i< e ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            adj.get(u).add(v+"("+w+")");
            

        }
        for(int i = 0 ; i<n;i++){
            System.out.println(i+"->"+adj.get(i));
        }
    }
}