package com.learn.java.functionalInterfaces;

import java.util.function.Function;

public class FunctionExample2 {

    static Function<String, String> function = name -> name.toUpperCase();
    static Function<String, String> addSomeString = name -> name.toUpperCase().concat(" default");

    public static String performConcat(String str) {
        return FunctionExample1.addSomeString.apply(str);
    }

    static void main(String[] args) {

        String res = performConcat("Hello");
        System.out.println("Result : "+ res);
    }
}
