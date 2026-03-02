package com.ht.concurrency.highlevel.callable;

import java.util.concurrent.*;

public class CallableFutureExample {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            Thread.sleep(1000);
            return 42;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Task submitted...");

        Integer result = future.get(); // Blocks until done

        System.out.println("Result: " + result);

        executor.shutdown();
    }
}