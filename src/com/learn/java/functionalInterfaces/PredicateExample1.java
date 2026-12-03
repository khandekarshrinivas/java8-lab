package com.learn.java.functionalInterfaces;

import java.util.function.Predicate;

public class PredicateExample1 {

    static Predicate<Integer> p1 = (i) -> i % 2 == 0;
    static Predicate<Integer> p2 = (i) -> i % 5 == 0;


    public static void predicateAnd(Integer number) {
        System.out.println("PredicateAnd, " + number + " Divisible by 2 and 5 = " + p1.and(p2).test(number));
    }

    public static void predicateOr(Integer number) {
        System.out.println("PredicateOr, " + number + " Divisible by 2 or 5 = " + p1.or(p2).test(number));
    }

    public static void predicateNegate(Integer number) {
        System.out.println("PredicateNegate, " + number + " Divisible by 2 or 5 = " + p1.or(p2).negate().test(number));
    }

    static void main(String[] args) {


        System.out.println("Predicate (Divisible by 2) = " + p1.test(10));

        predicateAnd(10);
        predicateAnd(9);

        predicateOr(10);
        predicateOr(9);

        predicateNegate(10);

    }
}
