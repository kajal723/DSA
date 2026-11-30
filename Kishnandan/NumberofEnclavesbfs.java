import java.util.*;
class NumberofEnclavesbfs {
    void dfs(int i,int j,int[][] grid){
        int[] dr={1,-1,0,0};
        int[] dc={0,0,1,-1};
        Queue<int[]> qe=new LinkedList<>();
        qe.add(new int[]{i,j});
        grid[i][j]=2;
        while(!qe.isEmpty()){
            int[] curr=qe.poll();
            int r=curr[0];
            int c=curr[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0&&nc>=0&&nr<grid.length&&nc<grid[0].length&&grid[nr][nc]==1){
                    grid[nr][nc]=2;
                    qe.add(new int[]{nr,nc});
                }
            }
        }
    }
    public int numEnclaves(int[][] grid) {
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1&&(i==0||j==0||i==grid.length-1||j==grid[0].length-1)){
                    dfs(i,j,grid);
                }
            }
        }
        int ans=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1)ans++;
            }
        }
        return ans;
    }
}
