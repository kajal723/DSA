import java.util.LinkedList;
import java.util.Queue;

public class RottonOranges {
  class Pair {
    int row,col;
    Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}
    public int orangesRotting(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int cnt = 0,ans = 0;
        for(int i = 0;i < n;i++){
            for(int j = 0;j < m;j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j));
                }
                if(grid[i][j] == 1){
                    cnt++;
                }
            }
        }
        while(!q.isEmpty() && cnt > 0){
            int s = q.size();
            for(int i = 0;i < s;i++){
                Pair p = q.poll();
                int r = p.row,c = p.col;
                if(r > 0 && grid[r-1][c] == 1){
                    grid[r-1][c] = 2;
                    cnt--;
                    q.add(new Pair(r-1,c));
                }
                if(r < n-1 && grid[r+1][c] == 1){
                    grid[r+1][c] = 2;
                    cnt--;
                    q.add(new Pair(r+1,c));
                }
                if(c > 0 && grid[r][c-1] == 1){
                    grid[r][c-1] = 2;
                    cnt--;
                    q.add(new Pair(r,c-1));
                }
                if(c < m-1 && grid[r][c+1] == 1){
                    grid[r][c+1] = 2;
                    cnt--;
                    q.add(new Pair(r,c+1));
                }
            }
            ans++;
        }
        if(cnt > 0) return -1;
        return ans;
    }
}

