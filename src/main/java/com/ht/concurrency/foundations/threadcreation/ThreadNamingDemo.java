package com.ht.concurrency.foundations.threadcreation;

/**
 * Example: Thread names and identification
 */
public class ThreadNamingDemo {

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> System.out.println("Running in " + Thread.currentThread().getName()));
        t1.setName("Worker-1");

        Thread t2 = new Thread(() -> System.out.println("Running in " + Thread.currentThread().getName()));
        t2.setName("Worker-2");

        t1.start();
        t2.start();
    }
}