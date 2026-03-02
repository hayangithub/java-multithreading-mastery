package com.ht.concurrency.advanced;

public class ThreadLocalExample {

    private static final ThreadLocal<Integer> threadLocal =
            ThreadLocal.withInitial(() -> 0);

    public static void main(String[] args) {

        Runnable task = () -> {
            threadLocal.set(threadLocal.get() + 1);
            System.out.println(Thread.currentThread().getName() +
                    " value: " + threadLocal.get());
        };

        for (int i = 0; i < 3; i++) {
            new Thread(task).start();
        }
    }
}