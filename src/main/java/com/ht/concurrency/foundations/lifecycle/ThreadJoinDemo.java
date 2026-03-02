package com.ht.concurrency.foundations.lifecycle;

/**
 * Demonstrates thread coordination using join()
 */
public class ThreadJoinDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 started");
            try { Thread.sleep(300); } catch (InterruptedException e) { }
            System.out.println("Thread 1 finished");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 started");
            try { Thread.sleep(100); } catch (InterruptedException e) { }
            System.out.println("Thread 2 finished");
        });

        t1.start();
        t1.join(); // Main waits for t1
        t2.start();
        t2.join(); // Main waits for t2

        System.out.println("Both threads finished");
    }
}