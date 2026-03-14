package h3.q17;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.*;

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
        int m = nextInt();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            Deque<Integer> deque = new ArrayDeque<>();
            deque.offer(i);
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);
            dist[i] = 0;
            parent[i] = -1;
            while (!deque.isEmpty()) {
                int poll = deque.poll();
                for (int neighbor : graph.get(poll)) {
                    if (dist[neighbor] == -1) {
                        dist[neighbor] = dist[poll] + 1;
                        parent[neighbor] = poll;
                        deque.offer(neighbor);
                    } else if (parent[poll] != neighbor) {
                        ans = Math.min(ans, dist[poll] + dist[neighbor] + 1);
                    }
                }
            }
        }

        if (ans == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }
    }
}
