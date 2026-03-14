package h4.q20;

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
        List<List<Integer>> route2Stop = new ArrayList<>();
        Map<Integer, List<Integer>> stop2Route = new HashMap<>();
        for (int i = 0; i < n; i++) {
            route2Stop.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            int m = nextInt();
            for (int j = 0; j < m; j++) {
                int stop = nextInt();
                route2Stop.get(i).add(stop);
                if (stop2Route.containsKey(stop)) {
                    stop2Route.get(stop).add(i);
                } else {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(i);
                    stop2Route.put(stop, temp);
                }
            }
        }

        int source = nextInt();
        int target = nextInt();
        if (source == target) {
            System.out.println(0);
            return;
        }

        int ans = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        boolean[] visitedRoute = new boolean[n];
        Set<Integer> visitedStop = new HashSet<>();
        deque.offer(source);
        visitedStop.add(source);
        while (!deque.isEmpty()) {
            ans++;
            int size = deque.size();
            for (int i = 0; i < size; i++) {
                int stop = deque.poll();
                for (int route : stop2Route.getOrDefault(stop, new ArrayList<>())) {
                    if (visitedRoute[route]) {
                        continue;
                    }
                    visitedRoute[route] = true;
                    for (int nextStop : route2Stop.get(route)) {
                        if (nextStop == target) {
                            System.out.println(ans);
                            return;
                        } else if (!visitedStop.contains(nextStop)) {
                            deque.offer(nextStop);
                            visitedStop.add(nextStop);
                        }
                    }
                }
            }
        }
        System.out.println(-1);
    }
}
