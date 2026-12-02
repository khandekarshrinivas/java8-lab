package com.learn.java.lambdas;

import java.util.Comparator;

public class ComparatorLambdaExample {

    static void main() {
        Comparator<Integer> comparator1 = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1.compareTo(o2);
            }
        };

        System.out.println("Result of the comparator is : " + comparator1.compare( 3, 2));


        Comparator<Integer> comparatorLambda = (a,b) -> a.compareTo(b);
        System.out.println("Result of the comparator using Lambda is : " + comparatorLambda.compare( 3, 2));

    }
}
