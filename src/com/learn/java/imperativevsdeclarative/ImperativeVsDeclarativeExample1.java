package com.learn.java.imperativevsdeclarative;

import java.util.stream.IntStream;

public class ImperativeVsDeclarativeExample1 {

    public static void main(String[] args) {

        //summation of first 100 numbers

        /*
        * Imperative - 'how' style of programming
        * */

        int sum=0;
        for( int i=0; i<=100; i++) sum+=i;
        System.out.println("Sum using Imperative Approach = "+sum);


        /*
         * Declarative - 'what' style of programming
         * */
        int sum1 = IntStream.rangeClosed(1, 100).parallel().sum();
        System.out.println("Sum using Declarative Approach = "+sum1);
    }
}
