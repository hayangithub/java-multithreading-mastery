package com.ht.concurrency.advanced;

import java.util.stream.IntStream;

public class ParallelStreamExample {

    public static void main(String[] args) {

        long sum = IntStream.rangeClosed(1, 1_000_000)
                .parallel()
                .sum();

        System.out.println("Sum: " + sum);
    }
}