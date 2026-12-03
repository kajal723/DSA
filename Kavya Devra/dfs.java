
import java.util.*;

class dfs {
    public static void main(String args[]) {

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int e=sc.nextInt();

        ArrayList<Integer>[] a = new ArrayList[n];

        for(int i=0;i<n;i++)
            a[i] = new ArrayList<>();

        for(int i=0;i<e;i++)
        {
            int u =sc.nextInt();
            int v=sc.nextInt();

            a[u].add(v);
            a[v].add(u);
        }

        int start = sc.nextInt();

        boolean vis[] = new boolean[n];

        Stack<Integer> s = new Stack<>();

        s.push(start);

        while(s.size()!=0)
        {
            int x = s.pop();

            if(vis[x]==false)
            {
                System.out.print(x+" ");
                vis[x]=true;
            }

            for(int i=a[x].size()-1;i>=0;i--)
            {
                int y = a[x].get(i);

                if(vis[y]==false)
                    s.push(y);
            }
        }
    }
}