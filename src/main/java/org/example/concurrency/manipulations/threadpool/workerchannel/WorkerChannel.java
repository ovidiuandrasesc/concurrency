package org.example.concurrency.manipulations.threadpool.workerchannel;

import org.example.concurrency.manipulations.threadpool.Worker;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class WorkerChannel {
    private final BlockingQueue<Worker> workerQueue;
    private final Thread[] channelThreads;

    public WorkerChannel(int threadCount, int queueSize) {
        this.workerQueue = new ArrayBlockingQueue<>(queueSize);
        channelThreads = new Thread[threadCount];
        for(int i=0; i< threadCount; i++) {
            Thread channelThread = new Thread(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        Worker task = workerQueue.take(); // waits for work
                        task.doingWork();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            channelThread.start();
            channelThreads[i] = channelThread;
        }
    }

    public void submit(Worker worker) throws InterruptedException {
        workerQueue.put(worker);
    }

    public void stop() {
        for (Thread channelThread : channelThreads) {
            channelThread.interrupt();
        }
    }
}
