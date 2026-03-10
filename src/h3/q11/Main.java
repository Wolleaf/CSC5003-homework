package h3.q11;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static int ans;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        TreeNode[] nodes = new TreeNode[n];
        Arrays.setAll(nodes, i -> new TreeNode());
        for (int i = 0; i < n; i++) {
            nodes[i].val = input.nextInt();
            int leftIndex = input.nextInt();
            int rightIndex = input.nextInt();
            if (leftIndex != -1) {
                nodes[i].left = nodes[leftIndex];
            }
            if (rightIndex != -1) {
                nodes[i].right = nodes[rightIndex];
            }
        }
        dfs(nodes[0]);
        System.out.println(ans);
    }

    private static int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = dfs(root.left);
        int right = dfs(root.right);
        ans = Math.max(ans, left + right);
        return Math.max(left, right) + 1;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }
}
