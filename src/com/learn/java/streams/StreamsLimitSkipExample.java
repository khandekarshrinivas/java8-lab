package com.learn.java.streams;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamsLimitSkipExample {

    public static Optional<Integer> limit(List<Integer> integerList) {
        return integerList.stream()
                .limit(2)
                .reduce((x,y) -> x+y);
    }

    public static Optional<Integer> skip(List<Integer> integerList) {
        return integerList.stream()
                .skip(2)
                .reduce((x,y) -> x+y);
    }

    static void main() {
        List<Integer> integerList = Arrays.asList(6,7,8,9,10);

        Optional<Integer> limitResult = limit(integerList);
        if (limitResult.isPresent())
            System.out.println("The limit result is : " + limitResult.get());
        else
            System.out.println("Input List is empty!!");

        Optional<Integer> skipResult = skip( integerList);
        if (skipResult.isPresent())
            System.out.println("The skip result is : " + skipResult.get());
        else
            System.out.println("Input List is empty!!");


    }
}
