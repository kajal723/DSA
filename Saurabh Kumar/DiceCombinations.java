import java.util.Scanner;
 
public class DiceCombinations {
 
  public static int mod = 1000000007;
 
    public static long helper(int i, int n, Long[] dp) {
        if (i > n) {
            return 0;
        }
        if (i == n) {
            return 1;
        }
        if (dp[i] != null) {
            return dp[i];
        }
 
        long c1 = helper(i + 1, n, dp);
        long c2 = helper(i + 2, n, dp);
        long c3 = helper(i + 3, n, dp);
        long c4 = helper(i + 4, n, dp);
        long c5 = helper(i + 5, n, dp);
        long c6 = helper(i + 6, n, dp);
 
        return dp[i] = (c1 + c2 + c3 + c4 + c5 + c6)% mod;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Long[] dp = new Long[n + 1];
 
        System.out.println(helper(0, n, dp));
        sc.close();
    }
}
