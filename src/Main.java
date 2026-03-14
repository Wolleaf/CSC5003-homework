import java.io.*;

public class Main {

    static int MOD = 1000000007;

    static StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

    static int nextInt() throws Exception {
        st.nextToken();
        return (int) st.nval;
    }

    public static void main(String[] args) throws Exception {
        int k = nextInt();
        int q = nextInt();
        int[] queries = new int[q];
        int maxQuery = 0;
        for (int i = 0; i < q; i++) {
            queries[i] = nextInt();
            maxQuery = Math.max(maxQuery, queries[i]);
        }

        int maxLength = maxQuery + 1;
        long[] sn = new long[maxLength];
        
        for (int i = 0; i < k && i < maxLength; i++) {
            sn[i] = 1;
        }
        
        long sum = 0;
        for (int i = 0; i < k && i < maxLength; i++) {
            sum = (sum + 1) % MOD;
        }

        for (int i = k; i < maxLength; i++) {
            sn[i] = sum;
            sum = (sum + sn[i] - sn[i - k]) % MOD;
            if (sum < 0) {
                sum += MOD;
            }
        }
        
        for (int i = 0; i < q; i++) {
            int idx = queries[i] - 1;
            out.println(sn[idx]);
        }
        out.flush();
    }
}
