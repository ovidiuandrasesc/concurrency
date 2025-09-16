package org.example.concurrency.manipulations.threadpool.looping;

import org.example.concurrency.manipulations.threadpool.workers.WorkerA;
import org.example.concurrency.manipulations.threadpool.workers.WorkerB;
import org.example.concurrency.manipulations.threadpool.workers.WorkerC;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SimpleThreadPool threadPool = new SimpleThreadPool(3, 5);

        WorkerA workerA = new WorkerA();
        WorkerB workerB = new WorkerB();
        WorkerC workerC = new WorkerC();

        for( int i = 0; i< 10; i++) {
            threadPool.submit(workerA);
            threadPool.submit(workerB);
            threadPool.submit(workerC);
        }

        Thread.sleep(1000); // let tasks finish
        threadPool.stop();
        System.out.println("Thread pool shutdown");
    }
}
