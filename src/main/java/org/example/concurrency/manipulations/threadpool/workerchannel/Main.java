package org.example.concurrency.manipulations.threadpool.workerchannel;

import org.example.concurrency.manipulations.threadpool.workers.WorkerA;
import org.example.concurrency.manipulations.threadpool.workers.WorkerB;
import org.example.concurrency.manipulations.threadpool.workers.WorkerC;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        WorkerChannel workerChannel = new WorkerChannel(3, 5);

        workerChannel.submit(new WorkerA());
        workerChannel.submit(new WorkerB());
        workerChannel.submit(new WorkerC());
        workerChannel.submit(new WorkerC());
        workerChannel.submit(new WorkerA());

        Thread.sleep(7000); // let tasks finish
        workerChannel.stop();
    }
}
