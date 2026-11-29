class Solution {
    public int numEnclaves(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        for(int r=0;r<m;r++){
            if(grid[r][0]==1){
                dfs(grid,r,0);
            }
            if(grid[r][n-1]==1){
                dfs(grid,r,n-1);
            }}
             for(int c=0;c<n;c++){
            if(grid[0][c]==1){
                dfs(grid,0,c);
            }
            if(grid[m-1][c]==1){
                dfs(grid,m-1,c);
            }
        }
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(grid[i][j]==1){
                        count++;
                    }
                }
            }
           
        
        
        return count;
        }
        void dfs(int grid[][],int i,int j){
            int m=grid.length;
        int n=grid[0].length;
            if(i<0 || j<0 ||i>=m || j>=n || grid[i][j]==0){
                return;
            }
            grid[i][j]=0;
            dfs(grid,i+1,j);
            dfs(grid,i-1,j);
            dfs(grid,i,j+1);
            dfs(grid,i,j-1);

        
    }
}
