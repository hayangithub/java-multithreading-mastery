package com.ht.concurrency.foundations.threadcreation;

/**
 * Example: Extending Thread class
 */
public class SimpleThread extends Thread {

    private String taskName;

    public SimpleThread(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        System.out.println(taskName + " is running on thread: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        SimpleThread t1 = new SimpleThread("Task 1");
        SimpleThread t2 = new SimpleThread("Task 2");

        t1.start();
        t2.start();
    }
}