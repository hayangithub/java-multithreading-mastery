package com.ht.concurrency.synchronization.volatileexample;

/**
 * Demonstrates visibility guarantee using volatile
 */
public class VolatileExample {

    private static volatile boolean flag = false;

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 waiting for flag...");
            while (!flag) {
                // Busy-wait until flag becomes true
            }
            System.out.println("Thread 1 detected flag = true!");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 setting flag in 2 seconds...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            flag = true;
            System.out.println("Thread 2 set flag = true");
        });

        t1.start();
        t2.start();
    }
}