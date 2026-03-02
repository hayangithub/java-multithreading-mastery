package com.ht.concurrency.foundations.lifecycle;

/**
 * Demonstrates yielding control between threads
 */
public class ThreadYieldDemo {

    public static void main(String[] args) {
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " running " + i);
                Thread.yield(); // Suggest to scheduler to pause
            }
        };

        Thread t1 = new Thread(task, "Thread-A");
        Thread t2 = new Thread(task, "Thread-B");

        t1.start();
        t2.start();
    }
}