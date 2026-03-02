package com.ht.concurrency.advanced;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinSumTask extends RecursiveTask<Long> {

    private final long[] array;
    private final int start, end;
    private static final int THRESHOLD = 10;

    public ForkJoinSumTask(long[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {

        if (end - start <= THRESHOLD) {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        }

        int mid = (start + end) / 2;

        ForkJoinSumTask left = new ForkJoinSumTask(array, start, mid);
        ForkJoinSumTask right = new ForkJoinSumTask(array, mid, end);

        left.fork();
        long rightResult = right.compute();
        long leftResult = left.join();

        return leftResult + rightResult;
    }

    public static void main(String[] args) {

        long[] numbers = new long[100];
        for (int i = 0; i < 100; i++) {
            numbers[i] = i + 1;
        }

        ForkJoinPool pool = new ForkJoinPool();
        long result = pool.invoke(new ForkJoinSumTask(numbers, 0, numbers.length));

        System.out.println("Sum: " + result);
    }
}