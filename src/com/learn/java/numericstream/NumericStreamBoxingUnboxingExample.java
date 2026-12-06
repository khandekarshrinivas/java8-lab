package com.learn.java.numericstream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumericStreamBoxingUnboxingExample {


    public static List<Integer> boxing() {

        return IntStream.rangeClosed(1, 10)
                .boxed()
                .collect(Collectors.toList());
    }

    public static int unboxing(List<Integer> integerList) {

        // Wrapper to primitive
        return integerList.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    static void main() {


        List<Integer> integerList = boxing();
        System.out.println("Boxing : " + integerList);

        System.out.println("UnBoxing " + unboxing(integerList));





    }
}
