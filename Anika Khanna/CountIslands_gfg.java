
class CountIslands_gfg {

    public int countIslands(char[][] grid) {
     int n = grid.length;
     int m = grid[0].length;

     int island=0;

     for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(grid[i][j] == 'L'){
            island++;
            dfs(i,j,grid);
            }

        }
     }
     return island;   
    }
    void dfs(int i,int j,char[][] grid){
        int n = grid.length;
        int m = grid[0].length;

        if(i<0 || j<0 || i>=n || j>=m || grid[i][j] == 'W')
        return;

        grid[i][j] = 'W';

        dfs(i+1,j,grid);
        dfs(i,j-1,grid);
        dfs(i,j+1,grid);
        dfs(i-1,j,grid);
        dfs(i+1,j-1,grid);
        dfs(i+1,j+1,grid);
        dfs(i-1,j-1,grid);
        dfs(i-1,j+1,grid);
    }
}
    

