import java.util.*;
public class DFS{
    static ArrayList<Integer> result = new ArrayList<>();
    static int[] vis;
    static void dfs(int start,ArrayList<ArrayList<Integer>> list)
    {
        vis[start] = 1;
        result.add(start);
        for (int i = 0; i < list.get(start).size(); i++) {
            int neighbor = list.get(start).get(i);
            if (vis[neighbor] == 0) {
                dfs(neighbor,list);
            }
        }
    }
    public static void main(String[] args){
        int v=5;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            list.add(new ArrayList<>());
        }
        vis = new int[v];
        list.get(0).add(1);
        list.get(1).add(0);
        list.get(1).add(2);
        list.get(2).add(1);
        list.get(2).add(3);
        list.get(3).add(2);
        list.get(3).add(4);
        list.get(4).add(3);
        for (int i = 0; i < v; i++) {
            if (vis[i] == 0) {
                dfs(i, list);
            }
        }
        for(int i=0;i<result.size();i++){
            System.out.print(result.get(i)+" ");
        }
    }
}
