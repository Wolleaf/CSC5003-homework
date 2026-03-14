package h5.q27;


import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.next();
        char[] chars = s.toCharArray();
        int n = s.length();
        int[] dp = new int[n];
        Arrays.setAll(dp, i -> i);

        boolean[][] isPal = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j > -1; j--) {
                if (chars[j] == chars[i] && (i - j <= 1 || isPal[j + 1][i - 1])) {
                    isPal[j][i] = true;

                    if (j == 0) {
                        dp[i] = 0;
                    } else {
                        dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                    }
                }
            }
        }
        System.out.println(dp[n - 1]);
    }
}
