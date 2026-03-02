package com.ht.concurrency.foundations.lifecycle;

/**
 * Demonstrates different thread states
 */
public class ThreadStateDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(500); // TIMED_WAITING
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread finished execution");
        });

        System.out.println("State after creation: " + t.getState()); // NEW
        t.start();
        System.out.println("State after start(): " + t.getState()); // RUNNABLE

        Thread.sleep(100); // Main sleeps, thread likely RUNNABLE or TIMED_WAITING
        System.out.println("State during sleep: " + t.getState());

        t.join();
        System.out.println("State after completion: " + t.getState()); // TERMINATED
    }
}