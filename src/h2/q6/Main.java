package h2.q6;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k = input.nextInt();
        List<int[]> kLists = new ArrayList<>(k);
        int ansLength = 0;
        for (int i = 0; i < k; i++) {
            int len = input.nextInt();
            int[] nums = new int[len];
            ansLength += len;
            for (int j = 0; j < len; j++) {
                nums[j] = input.nextInt();
            }
            kLists.add(nums);
        }

        int[] indexMap = new int[k];
        int[] ans = new int[ansLength];
        int ansIndex = 0;
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a -> kLists.get(a)[indexMap[a]]));
        for (int i = 0; i < k; i++) {
            if (kLists.get(i).length > 0) {
                priorityQueue.add(i);
            }
        }
        while (!priorityQueue.isEmpty()) {
            int poll = priorityQueue.poll();
            ans[ansIndex] = kLists.get(poll)[indexMap[poll]];
            ansIndex++;
            indexMap[poll]++;
            if (indexMap[poll] < kLists.get(poll).length) {
                priorityQueue.add(poll);
            }
        }
        System.out.println(ansLength);
        for (int i = 0; i < ansLength; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
