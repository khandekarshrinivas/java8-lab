package com.learn.java.parallelstream;

import java.util.function.Supplier;
import java.util.stream.IntStream;

public class ParallelStreamExample {

    public static long checkPerformanceResult(Supplier<Integer> supplier,int numberOfNumbers) {
        long startTime = System.currentTimeMillis();
        for(int i=0; i<numberOfNumbers; i++) {
            supplier.get();
        }
        long endTime = System.currentTimeMillis();
        return endTime-startTime;
    }

    public static int sumSequentialStream() {
        return IntStream.rangeClosed(1, 1000000)
                .sum();
    }

    public static int sumSParallelStream() {
        return IntStream.rangeClosed(1, 1000000 )
                .parallel()
                .sum();
    }

    static void main() {

        System.out.println(Runtime.getRuntime().availableProcessors());
        System.out.println("Sequential Stream Result = " + checkPerformanceResult(ParallelStreamExample::sumSequentialStream, 20));
        System.out.println("Parallel Stream Result = " + checkPerformanceResult(ParallelStreamExample::sumSParallelStream, 20));
    }
}
