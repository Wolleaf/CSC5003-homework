package h2.q8;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        Set<Integer> set = new HashSet<>(n);
        for (int i = 0; i < n; i++) {
            set.add(input.nextInt());
        }
        int ans = 0;
        for (int i : set) {
            if (set.contains(i - 1)) {
                continue;
            }
            int len = 1;
            while (set.contains(i + 1)) {
                len++;
                i++;
            }
            ans = Math.max(ans, len);
        }
        System.out.println(ans);
    }
}
