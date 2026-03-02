package com.ht.concurrency.advanced;

public class VisibilityProblem {

    private static boolean running = true;

    public static void main(String[] args) throws InterruptedException {

        Thread t = new Thread(() -> {
            while (running) {
                // May never stop without volatile
            }
            System.out.println("Stopped");
        });

        t.start();

        Thread.sleep(1000);
        running = false;
    }
}