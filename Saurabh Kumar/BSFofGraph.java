import java.util.*;
class Solution {
    
    static void helper(int i,ArrayList<Integer> ar,Queue<Integer> q, ArrayList<ArrayList<Integer>> adj ){
    
    boolean[] vis = new boolean[adj.size()];

           q.add(i);
           vis[i] = true;

           while (!q.isEmpty()) {
               int rem = q.poll();
               ar.add(rem);

               for (int num : adj.get(rem)) {
                   if (!vis[num]) {
                       vis[num] = true;
                       q.add(num);
                   }
               }
           }
       }
       
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        
        ArrayList<Integer> ar = new ArrayList<>();
                Queue<Integer> q = new LinkedList<>();

                 helper(0, ar, q, adj);
                 
                 return ar;
    }
}