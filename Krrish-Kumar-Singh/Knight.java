
import java.util.*;

public class Knight {
    public static boolean isSafe(int i,int j,boolean[][] board,int n) {
        if(i-2>=0 && j-1>=0 && board[i-2][j-1]) return false;
        if(i-2>=0 && j+1<n && board[i-2][j+1]) return false;
        if(i-1>=0 && j-2>=0 && board[i-1][j-2]) return false;
        if(i-1>=0 && j+2<n && board[i-1][j+2]) return false;
        if(i+1<n && j-2>=0 && board[i+1][j-2]) return false;
        if(i+1<n && j+2<n && board[i+1][j+2]) return false;
        if(i+2<n && j-1>=0 && board[i+2][j-1]) return false;
        if(i+2<n && j+1<n && board[i+2][j+1]) return false;

        return true;
    }

    public static int DFS(int i,int j,int placed,boolean[][] board,int n) {
        if(placed==n) return 1;

        if(i==n) return 0;

        int ni=i;
        int nj=j+1;

        if(nj==n) {
            ni=i+1;
            nj=0;
        }

        int count=0;

        if(isSafe(i,j,board,n)) {
            board[i][j]=true;
            count+=DFS(ni,nj,placed+1,board,n);
            board[i][j]=false;
        }

        count+=DFS(ni,nj,placed,board,n);

        return count;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        boolean[][] board=new boolean[n][n];

        System.out.println(DFS(0,0,0,board,n));
    }
}
