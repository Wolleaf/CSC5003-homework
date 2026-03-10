package h3.q13;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if (n == 0) {
            System.out.println(0);
            return;
        }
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
        int targetSum = input.nextInt();
        Map<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        System.out.println(dfs(nodes[0], map, targetSum, 0));
    }

    static int dfs(TreeNode root, Map<Long, Integer> map, int targetSum, long pathSum) {
        if (root == null) {
            return 0;
        }
        pathSum += root.val;
        long diff = pathSum - targetSum;
        int val = map.getOrDefault(diff, 0);
        map.merge(pathSum, 1, Integer::sum);
        int left = dfs(root.left, map, targetSum, pathSum);
        int right = dfs(root.right, map, targetSum, pathSum);
        map.merge(pathSum, -1, Integer::sum);
        return val + left + right;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }
}
