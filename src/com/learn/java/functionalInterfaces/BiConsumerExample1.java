package com.learn.java.functionalInterfaces;

import java.util.function.BiConsumer;

public class BiConsumerExample1 {

    static void main(String[] args) {
        BiConsumer<String, String> biConsumer = (a,b) -> {
            System.out.println("a = " +  ", b = "+b);
        };

        biConsumer.accept("Hello", "World");

        BiConsumer<Integer, Integer> addition = (a,b) -> {
            System.out.println("Addition = " + (a+b));
        };

        BiConsumer<Integer, Integer> multiplication = (a,b) -> {
            System.out.println("Multiplication = " + (a*b));
        };

        BiConsumer<Integer, Integer> division = (a,b) -> {
            System.out.println("Division = " + (a/b));
        };

        addition.andThen(multiplication.andThen(division)).accept(10, 5);



    }
}
