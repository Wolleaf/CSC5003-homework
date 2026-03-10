package h2.q4;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m = input.nextInt();
        int[][] nums = new int[m][2];
        for (int i = 0; i < m; i++) {
            nums[i][0] = input.nextInt();
            nums[i][1] = input.nextInt();
        }
        Arrays.sort(nums, Comparator.comparingInt(a -> a[0]));

        List<int[]> ans = new ArrayList<>();
        int i = 0;
        while (i < m) {
            int start = nums[i][0];
            int end = nums[i][1];
            int j = i + 1;
            while (j < m && nums[j][0] <= end) {
                end = Math.max(end, nums[j][1]);
                j++;
            }
            ans.add(new int[] {start, end});
            i = j;
        }
        System.out.println(ans.size());
        for (int[] pair : ans) {
            System.out.printf("%d %d", pair[0], pair[1]);
            System.out.println();
        }
    }
}
