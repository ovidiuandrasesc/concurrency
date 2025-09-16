package org.example.concurrency.forkjoin;

import java.util.concurrent.RecursiveAction;

public class RecursiveIncrementAction extends RecursiveAction {
    private final int[] array;
    private final int start;
    private final int end;

    private static final int THRESHOLD = 5;

    public RecursiveIncrementAction(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        int length = end - start;
        if (length <= THRESHOLD) {
            // Do work directly (side effect: mutate array)
            for (int i = start; i < end; i++) {
                array[i] = array[i] + 1;
                System.out.printf("Thread %s incremented index %d%n",
                        Thread.currentThread().getName(), i);
            }
        } else {
            int mid = (start + end) / 2;
            RecursiveIncrementAction left = new RecursiveIncrementAction(array, start, mid);
            RecursiveIncrementAction right = new RecursiveIncrementAction(array, mid, end);

            // Fork both and wait
            invokeAll(left, right);
        }
    }
}
