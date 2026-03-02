package com.ht.concurrency.highlevel.completablefuture;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

    public static void main(String[] args) {

        CompletableFuture.supplyAsync(() -> {
                    sleep(1000);
                    return "Hello";
                }).thenApply(result -> result + " World")
                .thenAccept(System.out::println);

        sleep(2000);
    }

    private static void sleep(long millis) {
        try { Thread.sleep(millis); }
        catch (InterruptedException e) { e.printStackTrace(); }
    }
}