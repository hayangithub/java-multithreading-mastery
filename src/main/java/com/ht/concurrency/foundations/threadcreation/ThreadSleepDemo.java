package com.ht.concurrency.foundations.threadcreation;

/**
 * Example: Pausing thread execution using sleep
 */
public class ThreadSleepDemo {

    public static void main(String[] args) {
        Runnable task = () -> {
            System.out.println("Start: " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // Pause for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("End: " + Thread.currentThread().getName());
        };

        Thread t1 = new Thread(task, "Thread-A");
        Thread t2 = new Thread(task, "Thread-B");

        t1.start();
        t2.start();
    }
}