import java.util.Scanner;
public class Main {
    static long[] dp = new long[101];

    static long fib(int n) {
        if (n == 1) {
            return 0;
        }

        if (n == 2) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        dp[n] = fib(n - 1) + fib(n - 2);

        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i <= 100; i++) {
            dp[i] = -1;
        }

        System.out.println(fib(n));

        sc.close();
    }
}
