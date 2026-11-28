class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v=adj.size();
        ArrayList<Integer>ans=new ArrayList<>();
        boolean visited[]=new boolean[v];
        for(int i=0;i<v;i++){
            if(!visited[i]) {
        func(i,visited,adj,ans);
        }}return ans;
    }
   
   
    void func(int curr, boolean visited[],ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans){
        visited[curr]=true;
        ans.add(curr);
        for(int i: adj.get(curr)){
        if(!visited[i]){
            func(i,visited,adj,ans);
        }}
    }
}


