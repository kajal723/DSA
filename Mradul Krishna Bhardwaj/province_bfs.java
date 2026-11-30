import java.util.LinkedList;
import java.util.Queue;

public class province_bfs {
    
    public int findCircleNum(int[][] isConnected) {
    int[] visited = new int[isConnected.length];

    int c=0;
    for(int i=0;i<isConnected.length;i++){

        if(visited[i] == 0){
            c++;
            Queue<Integer> queue = new LinkedList<>();
            queue.add(i);
            visited[i] = 1;

            while(!queue.isEmpty()){
                int curr = queue.poll();
                for(int j=0;j<isConnected.length;j++){
                    if(isConnected[curr][j] ==1 && visited[j]==0){
                        visited[j]=1;
                        queue.add(j);
                    }
                }
            }
        }
    } 
    return c;   
    }
    
}
