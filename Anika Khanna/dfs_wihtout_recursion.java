import java.util.*;
public class dfs_wihtout_recursion{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<vertices;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dfs(0,adj,vertices);
    }
    static void dfs(int node,ArrayList<ArrayList<Integer>> adj,int vertices){
        int[] visited = new int[vertices];
        Stack<Integer> stack = new Stack<>();

        stack.push(node);
        visited[node]=1;
        
        while(!stack.isEmpty()){
            int curr = stack.pop();
            System.out.print(curr+" ");

            for(int it:adj.get(curr)){
                if(visited[it] == 0){
                    visited[it]=1;
                    stack.push(it);
                    
                }
            }
        }   
    }
}