package com.ht.concurrency.synchronization.synchronizeddemo;

/**
 * Demonstrates using synchronized to prevent race conditions
 */
public class SynchronizedExample {

    private int count = 0;

    public synchronized void increment() {
        count++; // Thread-safe
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedExample counter = new SynchronizedExample();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count: " + counter.getCount()); // Always 2000
    }
}