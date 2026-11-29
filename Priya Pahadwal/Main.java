import java.util.*;
public class Main {
    static int solve(int n) {
        if (n == 0) {
            return 0;
        }
        int minSteps = Integer.MAX_VALUE;
        int temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            if (digit != 0) {
                int steps = 1 + solve(n - digit);
                minSteps = Math.min(minSteps, steps);
            }
            temp = temp / 10;
        }
        return minSteps;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(solve(n));
    }
}
