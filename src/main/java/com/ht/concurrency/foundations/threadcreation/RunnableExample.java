package com.ht.concurrency.foundations.threadcreation;

/**
 * Example: Implementing Runnable
 */
public class RunnableExample implements Runnable {

    private String taskName;

    public RunnableExample(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        System.out.println(taskName + " is running on thread: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new RunnableExample("Task 1"));
        Thread t2 = new Thread(new RunnableExample("Task 2"));

        t1.start();
        t2.start();
    }
}