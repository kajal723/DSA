import java.util.*;
public class Counting_Rooms {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] arr = new char[n][m];

        for(int i=0;i<n;i++){
        arr[i] = sc.next().toCharArray();
        }
        int rooms = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j] == '.'){
                    rooms++;
                    dfs(i,j,arr);
                }
            }
        }
        System.out.println(rooms);
    }
    static void dfs(int i,int j,char[][] arr){
        
        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{i,j});

        arr[i][j]='#';

        int[]xx = {1,-1,0,0};
        int[]yy = {0,0,1,-1};

        while(!stack.isEmpty()){
            int[] curr = stack.pop();
            int u = curr[0];
            int v = curr[1];
            for(int k=0;k<4;k++){
                int nx = u + xx[k];
                int ny = v + yy[k];

                if(nx >=0 && ny>=0 && nx<arr.length && ny<arr[0].length && arr[nx][ny] == '.'){
                    arr[nx][ny] = '#';
                    stack.push(new int[]{nx,ny});
                }
            }
        }
    }
}
