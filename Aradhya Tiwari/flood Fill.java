class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
          int visited[][]=new int[m][n];
        dfs(sr,sc,visited,color,image[sr][sc],image);
        return image;
        
    }
    void dfs(int i,int j,int visited[][],int color,int ogColor,int image[][]){
        int m=image.length;
        int n=image[0].length;
          
      if(i<0 || j<0 || i>=m || j>=n || image[i][j]==color || image[i][j]!=ogColor){
        return ;
      }
      image[i][j]=color;
      dfs(i-1,j,visited,color, ogColor,image);
      dfs(i,j-1,visited,color, ogColor,image);
      dfs(i+1,j,visited,color, ogColor,image);
      dfs(i,j+1,visited,color, ogColor,image);
        
        
    }
}
