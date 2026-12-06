package com.learn.java.numericstream;

import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

public class numericStreamMapExample {

    static List<Integer> mapToObj() {
        return IntStream.rangeClosed(1, 10)
                .mapToObj( i -> {
                    return new Integer(i);
                })
                .collect(toList());
    }

    static List<String> mapToStr() {
        return IntStream.rangeClosed(1, 10)
                .mapToObj( i -> {
                    return i+"-"+i;
                })
                .collect(toList());
    }

    static long mapToLong() {
        return IntStream.rangeClosed(1, 10)
                .mapToLong((i) -> i)
                .sum();
    }

    static double mapToDouble() {
        return IntStream.rangeClosed(1, 10)
                .mapToDouble((i) -> i)
                .sum();
    }

    static void main() {

        System.out.println("mapToObj = " + mapToObj());
        System.out.println("mapToStr = " + mapToStr());

        System.out.println("mapToLong = " + mapToLong());
        System.out.println("mapToDouble = " + mapToDouble());

    }
}
