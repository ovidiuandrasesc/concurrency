package org.example.concurrency.manipulations.threadpool.workers;

import org.example.concurrency.manipulations.threadpool.Worker;

import java.util.concurrent.BlockingQueue;

public class AbstractWorker extends Thread {
    private final BlockingQueue<Worker> taskQueue;

    public AbstractWorker(BlockingQueue<Worker> queue) {
        this.taskQueue = queue;
    }

    @Override
    public void run() {
        try{
            while(true) {
                Worker worker = taskQueue.take();
                worker.doingWork();
            }
        } catch (InterruptedException e) {
            // exit gracefully on shutdown
            Thread.currentThread().interrupt();
        }
    }
}
