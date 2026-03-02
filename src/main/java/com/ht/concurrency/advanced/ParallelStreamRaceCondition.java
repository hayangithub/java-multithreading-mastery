package com.ht.concurrency.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class ParallelStreamRaceCondition {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        IntStream.rangeClosed(1, 1000)
                .parallel()
                .forEach(list::add); // NOT thread-safe

        System.out.println("Size: " + list.size());
    }
}