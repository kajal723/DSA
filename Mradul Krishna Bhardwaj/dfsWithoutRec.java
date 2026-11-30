import java.util.*;
public class dfsWithoutRecursion{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int vert = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<vert;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<e;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dfs(0,adj,vert);
    }
    static void dfs(int node,ArrayList<ArrayList<Integer>> adj,int vertices){
        int[] visited = new int[vertices];
        Stack<Integer> stack = new Stack<>();

        stack.push(node);
        visited[node]=1;
        
        while(!stack.isEmpty()){
            int st = stack.pop();
            System.out.print(st+" ");

            for(int it:adj.get(st)){
                if(visited[it] == 0){
                    visited[it]=1;
                    stack.push(it);
                    
                }
            }
        }   
    }
}
