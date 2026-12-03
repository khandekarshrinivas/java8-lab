package com.learn.java.functionalInterfaces;

import java.util.function.Function;

public class FunctionExample1 {

    static Function<String, String> function = name -> name.toUpperCase();
    static Function<String, String> addSomeString = name -> name.toUpperCase().concat(" World");

    static void main(String[] args) {

        System.out.println("Result is : " + function.apply("welcome to Java8"));

        System.out.println("Result is : " + function.andThen(addSomeString).apply("welcome to java8"));

        System.out.println("Result is : " + function.compose(addSomeString).apply("welcome to java8"));

    }
}
