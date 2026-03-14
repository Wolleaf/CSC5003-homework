package h3.q16;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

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
        int[] edges = new int[n];
        for (int i = 0; i < n; i++) {
            edges[i] = nextInt();
        }
        int[] times = new int[n];

        int now = 1;
        int ans = -1;
        for (int i = 0; i < n; i++) {
            if (times[i] != 0) {
                continue;
            }

            int startTime = now;
            int cur = i;
            while (cur != -1 && times[cur] == 0) {
                times[cur] = now;
                now++;
                cur = edges[cur];
            }

            if (cur != -1 && times[cur] >= startTime) {
                ans = Math.max(ans, now - times[cur]);
            }
        }
        System.out.println(ans);
    }
}
