import java.util.LinkedList;
import java.util.Queue;

public class NumOfIslandsBFS {
    public void bfs(char grid[][],boolean vis[][],int i,int j){
        int m = grid.length;
        int n = grid[0].length;
        vis[i][j] = true;
        Queue<Pair> que = new LinkedList<>();
        que.add(new Pair(i,j));
        while(!que.isEmpty()){
            Pair p = que.poll();
            if(p.i < m && p.j-1 >= 0){
                if((grid[p.i][p.j-1]  == '1') && (!vis[p.i][p.j-1])){
                    vis[p.i][p.j-1] = true;
                    que.add(new Pair(p.i,p.j-1));   
                }
            }
            if(p.i < m && p.j+1 < n){
                if((grid[p.i][p.j+1]  == '1') && (!vis[p.i][p.j+1])){
                    vis[p.i][p.j+1] = true;
                    que.add(new Pair(p.i,p.j+1));   
                }
            }
            if(p.i+1 < m && p.j < n){
                if((grid[p.i+1][p.j]  == '1') && (!vis[p.i+1][p.j])){
                    vis[p.i+1][p.j] = true;
                    que.add(new Pair(p.i+1,p.j));   
                }
            }
            if(p.i-1 >=0 && p.j < n){
                if((grid[p.i-1][p.j]  == '1') && (!vis[p.i-1][p.j])){
                    vis[p.i-1][p.j] = true;
                    que.add(new Pair(p.i-1,p.j));   
                }
            }
        }
    }
    static class Pair{
        int i;
        int j;
        Pair(int i,int j){
            this.i = i;
            this.j = j;
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
     boolean vis[][] = new boolean[m][n];
        int count = 0;
     for(int i = 0;i < m;i++){
        for(int j = 0;j < n;j++){
            if(!vis[i][j] && grid[i][j] == '1'){
                bfs(grid,vis,i,j);
                count++;
            }
        }
     }
     return count;
    }
}

