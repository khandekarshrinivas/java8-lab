package com.learn.java.numericstream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class NumericStreamExample {


    public static int sumOfNumbers(List<Integer> integerList) {
        return integerList.stream().reduce(0, (x, y) -> x+y);
    }

    public static int sumOfNumbersIntStream() {
        return IntStream.rangeClosed(1,6)
                .sum();
    }

    static void main() {

        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6);
        System.out.println("Sum of N Numbers : " + sumOfNumbers(integerList));

        System.out.println("Sum of N Numbers using IntStream: " + sumOfNumbersIntStream());
    }
}
