package com.learn.java.streams;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamOfGenerateIterateExample {

    static void main() {
        System.out.println("Stream Of method");
        Stream<String> stringStream = Stream.of("Adam", "Dan", "Julie");
        stringStream.forEach(System.out::println);

        System.out.println("Stream iterate method");
        Stream.iterate(1, x->x*2)
                .limit(10)
                .forEach(System.out::println);

        System.out.println("Stream generate method");
        Supplier<Integer> integerSupplier = new Random()::nextInt;
        Stream.generate(integerSupplier)
                .limit(10)
                .forEach(System.out::println);;

    }
}
