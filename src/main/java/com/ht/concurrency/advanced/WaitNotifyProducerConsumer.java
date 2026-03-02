package com.ht.concurrency.advanced;

import java.util.LinkedList;
import java.util.Queue;

public class WaitNotifyProducerConsumer {

    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 5;

    public void produce() throws InterruptedException {
        int value = 0;
        while (true) {
            synchronized (this) {
                while (queue.size() == capacity) {
                    wait();
                }

                System.out.println("Produced: " + value);
                queue.add(value++);
                notify();
            }
            Thread.sleep(500);
        }
    }

    public void consume() throws InterruptedException {
        while (true) {
            synchronized (this) {
                while (queue.isEmpty()) {
                    wait();
                }

                int value = queue.poll();
                System.out.println("Consumed: " + value);
                notify();
            }
            Thread.sleep(800);
        }
    }

    public static void main(String[] args) {
        WaitNotifyProducerConsumer pc = new WaitNotifyProducerConsumer();

        new Thread(() -> {
            try { pc.produce(); } catch (InterruptedException ignored) {}
        }).start();

        new Thread(() -> {
            try { pc.consume(); } catch (InterruptedException ignored) {}
        }).start();
    }
}