package com.learn.java.functionalInterfaces;

import java.util.function.UnaryOperator;

public class UnaryOperatorExample {

    static UnaryOperator<String> unaryOperator = s -> new StringBuilder(s).reverse().toString();

    static void main(String[] args) {
        System.out.println("UnaryOperator after reversing the string : " + unaryOperator.apply("Java8"));
    }
}
