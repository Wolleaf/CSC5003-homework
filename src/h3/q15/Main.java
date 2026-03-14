package h3.q15;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int nextInt() {
        try {
            st.nextToken();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (int) st.nval;
    }

    public static void main(String[] args) {
        int n = nextInt();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            int outDegree = nextInt();
            for (int j = 0; j < outDegree; j++) {
                graph.get(i).add(nextInt());
            }
        }

        int[] state = new int[n];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (dfs(graph, state, i)) {
                ans.add(i);
            }
        }

        System.out.println(ans.size());
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }

    static boolean dfs(List<List<Integer>> graph, int[] state, int cur) {
        if (state[cur] != 0) {
            return state[cur] == 2;
        }
        state[cur] = 1;
        for (int next : graph.get(cur)) {
            if (state[next] == 1 || !dfs(graph, state, next)) {
                return false;
            }
        }
        state[cur] = 2;
        return true;
    }
}
