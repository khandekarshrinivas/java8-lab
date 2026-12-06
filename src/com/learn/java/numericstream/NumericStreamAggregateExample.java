package com.learn.java.numericstream;

import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class NumericStreamAggregateExample {

    static void main() {

        int sum = IntStream.rangeClosed(1,50).sum();
        System.out.println("Sum = "+ sum);

        OptionalInt maxVal = IntStream.rangeClosed(1,50).max();
        System.out.println("MAX VALUE is = "+ maxVal);
        System.out.println(maxVal.isPresent() ? maxVal.getAsInt() : 0);
        OptionalInt maxVal1 = IntStream.rangeClosed(0,0).max();
        System.out.println("MAX VALUE is = "+ maxVal1);
        System.out.println(maxVal1.isPresent() ? maxVal1.getAsInt() : 0);

        OptionalLong optionalLong = LongStream.rangeClosed(50, 100).min();
        System.out.println(optionalLong.isPresent() ? optionalLong.getAsLong() : 0);


        OptionalDouble optionalDoubleAvg = IntStream.rangeClosed(1, 50).average();
        System.out.println(optionalDoubleAvg.isPresent() ? optionalDoubleAvg.getAsDouble() : 0.0);



    }
}
