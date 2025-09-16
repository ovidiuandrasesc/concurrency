package org.example.concurrency.forkjoin;

import java.util.concurrent.RecursiveTask;

public class RecursiveSumTask extends RecursiveTask<Long> {

    private final int[] numbers;
    private final int start;
    private final int end;
    private final int threshold = 1_000;

    public RecursiveSumTask(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        int length = end - start;
        if(length < threshold) {
            System.out.println("Calculating sum directly for: " + start + " to " + end);
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += numbers[i];
            }
            return sum;
        }

        System.out.println("Calculating sum recursively for: " + start + " to " + end);
        int mid = (start + end) / 2;
        RecursiveSumTask firstHalf = new RecursiveSumTask(numbers, start, mid);
        RecursiveSumTask secondHalf = new RecursiveSumTask(numbers, mid, end);

        firstHalf.fork();

        // compute other directly, then join forked one
        long rightResult = secondHalf.compute();
        long leftResult = firstHalf.join();

        return leftResult + rightResult;
    }
}
