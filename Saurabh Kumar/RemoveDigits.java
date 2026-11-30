import java.util.Scanner;
 
public class RemoveDigits {
    
    public static int helper(int n) {
        int res = 0;
        while (n > 0) {
            int rem = n % 10;
            if (rem > res) {
                res = rem;
            }
            n /= 10;
        }
        return res;
    }
 
    public static int countWays(int n) {
        int step = 0;
        while (n > 0) {
            int max = helper(n);
            n = n - max;
            step++;
        }
        return step;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println(countWays(n));
        }
        sc.close();
    }
}
