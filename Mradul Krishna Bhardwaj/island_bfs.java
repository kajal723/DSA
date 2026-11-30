import java.util.LinkedList;
import java.util.Queue;

public class island_bfs {
    public int numIslands(char[][] grid) {
    int[][] visited = new int[grid.length][grid[0].length];

    int[] xx={1,-1,0,0};
    int[] yy={0,0,1,-1};

    int c=0;
    for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j] == '1' && visited[i][j] == 0){
                c++;
                Queue<int[]> queue = new LinkedList<>();
                queue.add(new int[]{i,j});
                
                visited[i][j] = 1;
                grid[i][j] = '0';
                while(!queue.isEmpty()){
                    int[] u = queue.poll();
                    int x = u[0];
                    int y = u[1];

                    for(int k=0;k<4;k++){
                        int nx = x + xx[k];
                        int ny = y+yy[k];
                    if(nx>=0 && ny>=0 && nx<grid.length && ny<grid[0].length && grid[nx][ny] == '1' && visited[nx][ny]==0){
                            visited[nx][ny]=1;
                            queue.add(new int[]{nx,ny});
                        }
                    }
                }

            }
        }
    }
    return c;  
    }
}
