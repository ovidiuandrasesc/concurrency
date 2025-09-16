package org.example.concurrency.manipulations.threadpool.looping;

import org.example.concurrency.manipulations.threadpool.Worker;
import org.example.concurrency.manipulations.threadpool.workers.AbstractWorker;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class SimpleThreadPool {
    private Thread[] workers;
    private final BlockingQueue<Worker> taskQueue;
    boolean isStopped = false;

    public SimpleThreadPool(int noOfThreads,int capacity) {
        taskQueue = new ArrayBlockingQueue<>(capacity);
        workers = new Thread[noOfThreads];

        for (int i = 0; i < noOfThreads; i++) {
            workers[i] = new AbstractWorker(taskQueue);
            workers[i].start();
        }
    }

    public void submit(Worker task) throws InterruptedException {
        if( isStopped ) throw new IllegalStateException("ThreadPool is stopped");
        taskQueue.put(task);
    }

    public void stop() {
        isStopped = true;
        for(Thread thread : workers) {
            thread.interrupt();
        }
    }
}
