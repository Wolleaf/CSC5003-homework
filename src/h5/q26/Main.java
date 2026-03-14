package h5.q26;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.next();
        System.out.println(longestSubstring(s));
    }

    static int longestSubstring(String s) {
        int ans = 0;
        char[] charArray = s.toCharArray();
        int n = charArray.length;
        boolean[][] dp = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j > -1; j--) {
                if (i - j <= 1 || dp[j + 1][i - 1]) {
                    dp[j][i] = charArray[i] == charArray[j];
                }
                if (dp[j][i]) {
                    ans = Math.max(ans, i - j + 1);
                }
            }
        }
        return ans;
    }
}
