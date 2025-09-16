package org.example.concurrency.manipulations.countdownlatch.etl;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        // simulate ETL process
        EtlService etlService = new EtlService(5);
        etlService.startEtlProcess();

    }
}
