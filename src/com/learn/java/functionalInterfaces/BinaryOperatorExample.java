package com.learn.java.functionalInterfaces;

import java.util.Comparator;
import java.util.function.BinaryOperator;

public class BinaryOperatorExample {

    static BinaryOperator<Integer> binaryOperator = (a, b) -> a*b;

    static Comparator<Integer> comparator = (a, b) -> a.compareTo(b);

    static void main(String[] args) {
        System.out.println("Multiplication of 2 numbers using BinaryOperator Functional Interface : " + binaryOperator.apply(10, 30));

        BinaryOperator<Integer> maxBy = BinaryOperator.maxBy(comparator);
        System.out.println("Result of MaxBy is : " + maxBy.apply(10, 20));

        BinaryOperator<Integer> minBy = BinaryOperator.minBy(comparator);
        System.out.println("Result of MinBy is : " + minBy.apply(10, 20));

    }
}
