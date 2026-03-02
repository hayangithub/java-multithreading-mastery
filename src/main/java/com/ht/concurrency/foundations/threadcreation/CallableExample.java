package com.ht.concurrency.foundations.threadcreation;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * Example: Using Callable with FutureTask
 */
public class CallableExample implements Callable<String> {

    private String taskName;

    public CallableExample(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public String call() throws Exception {
        return taskName + " is completed on thread: " + Thread.currentThread().getName();
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CallableExample task = new CallableExample("Task 1");
        FutureTask<String> future = new FutureTask<>(task);

        Thread t = new Thread(future);
        t.start();

        // Wait for result
        System.out.println(future.get());
    }
}