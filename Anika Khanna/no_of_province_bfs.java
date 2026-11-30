import java.util.LinkedList;
import java.util.Queue;

public class no_of_province_bfs {
    
    public int findCircleNum(int[][] isConnected) {
    int[] visited = new int[isConnected.length];

    int c=0;
    for(int i=0;i<isConnected.length;i++){

        if(visited[i] == 0){
            c++;
            Queue<Integer> q = new LinkedList<>();
            q.add(i);
            visited[i] = 1;

            while(!q.isEmpty()){
                int curr = q.poll();
                for(int j=0;j<isConnected.length;j++){
                    if(isConnected[curr][j] ==1 && visited[j]==0){
                        visited[j]=1;
                        q.add(j);
                    }
                }
            }
        }
    } 
    return c;   
    }
    
}
