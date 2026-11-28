import java.util.Stack;

public class DFSWITHOUTRECUR {
  
    public void dfs(boolean vis[],int i,int adj[][]){
        Stack<Integer> st = new Stack<>();
        st.push(i);
        vis[i] = true;
        while(!st.isEmpty()){
            int node = st.pop();
            for(int j = adj.length-1;j >= 0;j--){
                if(adj[node][j] == 1 && !vis[j]){
                    st.push(j);
                    vis[j] = true;
                }
            }
        }
    }
}

