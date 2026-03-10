package h3.q14;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        TreeNode[] nodes = new TreeNode[n];
        Arrays.setAll(nodes, i -> new TreeNode());
        for (int i = 0; i < n; i++) {
            int val = input.nextInt();
            int left = input.nextInt();
            int right = input.nextInt();
            nodes[i].val = val;
            if (left != -1) {
                nodes[i].left = nodes[left];
            }
            if (right != -1) {
                nodes[i].right = nodes[right];
            }
        }
        dfs(nodes[0]);
        System.out.println(ans);
    }

    static int ans = Integer.MIN_VALUE;

    static int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(dfs(root.left), 0);
        int right = Math.max(dfs(root.right), 0);
        ans = Math.max(ans, left + right + root.val);
        return Math.max(left, right) + root.val;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }
}
