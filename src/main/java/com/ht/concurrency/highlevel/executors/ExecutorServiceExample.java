package com.ht.concurrency.highlevel.executors;

import java.util.concurrent.*;

public class ExecutorServiceExample {

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable task = () ->
                System.out.println(Thread.currentThread().getName() + " executing task");

        for (int i = 0; i < 5; i++) {
            executor.submit(task);
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}