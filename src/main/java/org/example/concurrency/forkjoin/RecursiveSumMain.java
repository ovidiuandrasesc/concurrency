package org.example.concurrency.forkjoin;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;

public class RecursiveSumMain {
    public static void main(String []args) {
        Random random = new Random();

        var integers = getMillionIntegers(random);

        long start = System.currentTimeMillis();
        try( ForkJoinPool pool = new ForkJoinPool()) {
            RecursiveSumTask task = new RecursiveSumTask(integers, 0, integers.length);
            long result = pool.invoke(task);

            System.out.println("Sum = " + result);
        }
        long end = System.currentTimeMillis();
        System.out.println("Time taken with ForkJoin: " + (end - start) + " ms");

        start = System.currentTimeMillis();
        long sum = sumArray(integers);
        end = System.currentTimeMillis();
        System.out.println("Sum = " + sum);
        System.out.println("Time taken without ForkJoin: " + (end - start) + " ms");

    }

    public static Long sumArray(int[] numbers) {
        long sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static int[] getMillionIntegers(Random random) {
        int size = 1_000_000; // one million
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(0, 100);
        }
        return numbers;
    }
}
