package com.ht.concurrency.interview;

import java.util.concurrent.atomic.AtomicInteger;

class Counter {
    // Fix #1 - Using synchronized
    // int count = 0;
    // synchronized void increment() { count++; }

    // Fix #2 - Using AtomicInteger
    AtomicInteger count = new AtomicInteger(0);
    void increment() { count.incrementAndGet(); }
}

public class RaceConditionDemo {

    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.count);
    }
}