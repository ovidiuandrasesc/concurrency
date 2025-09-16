package org.example.concurrency.forkjoin;

import java.util.concurrent.ForkJoinPool;

public class RecursiveIncrementMain {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        try (ForkJoinPool pool = new ForkJoinPool()) {

            RecursiveIncrementAction action = new RecursiveIncrementAction(numbers, 0, numbers.length);
            pool.invoke(action);

            System.out.println("Final array:");
            for (int n : numbers) {
                System.out.print(n + " ");
            }
        }
    }
}
