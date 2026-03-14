package h2.q9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static int MAX_VAL = 1000000;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] an = new int[n];
        for (int i = 0; i < n; i++) {
            an[i] = input.nextInt();
        }
        List<Integer>[] positions = new ArrayList[MAX_VAL + 1];
        for (int i = 0; i < n; i++) {
            if (positions[an[i]] == null) {
                positions[an[i]] = new ArrayList<>();
            }
            positions[an[i]].add(i);
        }

        int q = input.nextInt();
        for (int i = 0; i < q; i++) {
            int m = input.nextInt();
            int[] bm = new int[m];
            for (int j = 0; j < m; j++) {
                bm[j] = input.nextInt();
            }

            int curPos = -1;
            boolean isSubseq= true;
            for (int j = 0; j < m; j++) {
                if (positions[bm[j]] == null) {
                    isSubseq = false;
                    break;
                }
                int nextPos = findFirstGreaterPos(positions[bm[j]], curPos);
                if (nextPos == -1) {
                    isSubseq = false;
                    break;
                }
                curPos = nextPos;
            }
            if (isSubseq) {
                System.out.println("TAK");
            } else {
                System.out.println("NIE");
            }
        }
    }

    static int findFirstGreaterPos(List<Integer> list, int target) {
        int left = -1;
        int right = list.size();
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return right == list.size() ? -1 : list.get(right);
    }
}
