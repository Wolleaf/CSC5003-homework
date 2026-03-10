package h2.q7;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        Task[] tasks = new Task[n];
        for (int i = 0; i < n; i++) {
            int enqueueTime = input.nextInt();
            int processingTime = input.nextInt();
            tasks[i] = new Task(i, enqueueTime, processingTime);
        }
        Arrays.sort(tasks, (a, b) -> {
            if (a.enqueueTime == b.enqueueTime && a.processingTime == b.processingTime) {
                return Integer.compare(a.index, b.index);
            }
            if (a.enqueueTime == b.enqueueTime) {
                return Long.compare(a.processingTime, b.processingTime);
            }
            return Long.compare(a.enqueueTime, b.enqueueTime);
        });

        PriorityQueue<Task> priorityQueue = new PriorityQueue<>((a, b) -> {
            if (a.processingTime == b.processingTime) {
                return Integer.compare(a.index, b.index);
            }
            return Long.compare(a.processingTime, b.processingTime);
        });
    }

    static class Task {
        int index;
        long enqueueTime;
        long processingTime;

        public Task(int index, int enqueueTime, int processingTime) {
            this.index = index;
            this.enqueueTime = enqueueTime;
            this.processingTime = processingTime;
        }
    }
}
