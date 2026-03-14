package h3.q12;

import javax.swing.tree.TreeNode;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        TreeNode[] nodes = new TreeNode[n];
        Arrays.setAll(nodes, i -> new TreeNode());
        for (int i = 0; i < n - 1; i++) {
            int u = input.nextInt();
            int v = input.nextInt();
            nodes[u].neighbors.add(nodes[v]);
            nodes[v].neighbors.add(nodes[u]);
        }
        Set<TreeNode> visited = new HashSet<>();

    }

    static class TreeNode {
        List<TreeNode> neighbors;

        TreeNode() {
            neighbors = new ArrayList<>();
        }
    }
}
