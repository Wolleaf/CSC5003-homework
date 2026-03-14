package h3.q12;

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
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < n - 1; i++) {
            int u = nextInt() - 1;
            int v = nextInt() - 1;
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offer(0);
        visited[0] = true;
        int firstEndPoint = 0;
        while (!deque.isEmpty()) {
            int size = deque.size();
            firstEndPoint = deque.peek();
            for (int i = 0; i < size; i++) {
                int poll = deque.poll();
                for (int neighbor : graph.get(poll)) {
                    if (visited[neighbor]) {
                        continue;
                    }
                    deque.offer(neighbor);
                    visited[poll] = true;
                }
            }
        }

        int ans = 0;
        visited = new boolean[n];
        deque.offer(firstEndPoint);
        visited[firstEndPoint] = true;
        while (!deque.isEmpty()) {
            ans++;
            int size = deque.size();
            for (int i = 0; i < size; i++) {
                int poll = deque.poll();
                for (int neighbor : graph.get(poll)) {
                    if (visited[neighbor]) {
                        continue;
                    }
                    deque.offer(neighbor);
                    visited[poll] = true;
                }
            }
        }
        System.out.println(ans - 1);
    }
}
