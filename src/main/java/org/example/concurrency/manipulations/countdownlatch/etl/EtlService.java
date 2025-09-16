package org.example.concurrency.manipulations.countdownlatch.etl;

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class EtlService {
    private final int nrOfChuncks;
    private final Random random = new Random();
    private final CountDownLatch countDownLatch;

    public EtlService(int nrOfChuncks) {
        this.nrOfChuncks = nrOfChuncks;
        this.countDownLatch = new CountDownLatch(nrOfChuncks);
    }

    public void startEtlProcess() throws InterruptedException {
        for(int i=0;i<nrOfChuncks;i++) {
            Thread thread = new Thread(() -> {
                try {
                    EtlWorker etlworker = new EtlWorker("ETLProcess" + random.nextInt(100) + 1);
                    etlworker.process();
                    etlworker.transform();
                    etlworker.load();
                }catch (RuntimeException e) {
                    System.out.println("ETL process failed: " + e.getMessage());
                } finally {
                    countDownLatch.countDown();
                }
            });
            thread.start();
        }

        countDownLatch.await();
        System.out.println("ETL Process is completed");
    }
}
