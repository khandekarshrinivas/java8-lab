package com.learn.java.numericstream;

import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class NumericStreamRangesExample {

    static void main() {

        System.out.println("\nIntStream Range : ");
        System.out.println("IntStream Range Count : " + IntStream.range(1, 50).count());
        IntStream.range(1, 50).forEach(value -> System.out.print(value + ", "));

        System.out.println("\nIntStream RangeClosed : ");
        System.out.println("IntStream RangeClosed Count : " + IntStream.rangeClosed(1, 50).count());
        IntStream.rangeClosed(1, 50).forEach(value -> System.out.print(value + ", "));

        System.out.println("\n\nLongStream Range : ");
        System.out.println("LongStream Range Count : " + LongStream.range(1, 50).count());
        LongStream.range(1, 50).forEach(value -> System.out.print(value + ", "));

        System.out.println("\nLongStream RangeClosed : ");
        System.out.println("LongStream RangeClosed Count : " + LongStream.rangeClosed(1, 50).count());
        LongStream.rangeClosed(1, 50).forEach(value -> System.out.print(value + ", "));


        System.out.println("\n\n DoubleStream RangeClosed : ");
        IntStream.range(1, 50).asDoubleStream().forEach(value -> System.out.print(value + ", "));
    }
}
