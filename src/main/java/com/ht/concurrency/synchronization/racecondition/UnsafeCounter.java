package com.ht.concurrency.synchronization.racecondition;

/**
 * Demonstrates a race condition when multiple threads increment a shared counter
 */
public class UnsafeCounter {

    private int count = 0;

    public void increment() {
        count++; // Not atomic → race condition
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        UnsafeCounter counter = new UnsafeCounter();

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

        System.out.println("Final count: " + counter.getCount());
        // Expected 2000, likely less due to race condition
    }
}