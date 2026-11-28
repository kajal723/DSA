class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v=adj.size();
        ArrayList<Integer>al=new ArrayList<>();
        Queue<Integer>q=new LinkedList<>();
        int visit[]=new int[v];
       
    q.add(0);
    visit[0]=1; 
    while(!q.isEmpty()){
        int a=q.poll();
        al.add(a);
        for(int i:adj.get(a)){
            if(visit[i]==0){
                visit[i]=1;
                q.add(i);
            }
        }
    }
    return al;
    }
}
