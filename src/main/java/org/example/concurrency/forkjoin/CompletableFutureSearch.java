package org.example.concurrency.forkjoin;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureSearch {
    public static void main(String[] args) {
        String[] words = getWords();

        int chunks = 10;
        int chunkSize = words.length / chunks;
        List<CompletableFuture<Integer>> futures = new ArrayList<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {

            for( int i =0 ;i < words.length; i= i+ chunkSize) {
                int start = i;
                int end = Math.min(i + chunkSize, words.length);
                CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
                    int count = 0;
                    for (int j = start; j < end; j++) {
                        if (words[j].equals("needle")) {
                            count++;
                        }
                    }
                    System.out.printf("Thread %s handled [%d .. %d)%n",
                            Thread.currentThread().getName(), start,end);
                    return count;
                }, pool);
                futures.add(future);
            }
        }

        int occurrences = futures.stream().mapToInt(CompletableFuture::join).sum();

        System.out.println("Found " + occurrences + " occurrences of 'needle'");

    }

    private static String[] getWords() {
        String[] words = new String[10_000];
        for (int i = 0; i < words.length; i++) {
            words[i] = (i % 777 == 0) ? "needle" : "hay";
        }
        return words;
    }
}
