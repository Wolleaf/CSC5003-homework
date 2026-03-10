package h2.q5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[][] nums = new int[n][2];
        for (int i = 0; i < n; i++) {
            nums[i][0] = input.nextInt();
            nums[i][1] = input.nextInt();
        }
        Arrays.sort(nums, Comparator.comparingInt(a -> a[1]));

        int i = 0;
        int ans = 0;
        while (i < n) {
            int end = nums[i][1];
            int j = i + 1;
            while (j < n && nums[j][0] < end) {
                j++;
            }
            i = j;
            ans++;
        }
        System.out.println(n - ans);
    }
}
