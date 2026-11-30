class Solution {
    void dfs(int i,int j,char[][] grid){
        if(i<0||j<0||i>=grid.length||j>=grid[0].length||grid[i][j]=='W')return;
        grid[i][j]='W';
        dfs(i+1,j,grid);
        dfs(i,j+1,grid);
        dfs(i-1,j,grid);
        dfs(i,j-1,grid);
        dfs(i+1,j+1,grid);
        dfs(i-1,j-1,grid);
        dfs(i-1,j+1,grid);
        dfs(i+1,j-1,grid);
    }
    public int countIslands(char[][] grid) {
        int ans=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='L'){
                    ans++;
                    dfs(i,j,grid);
                }
            }
        }
        return ans;
    }
}
