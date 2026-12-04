package com.learn.java.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamReduceExample {

    public static Integer performMultiplication(List<Integer> numbers) {
        return numbers.stream()
                //1
                //3
                //5
                //7
                // a=1, b=1, results return = 1
                //a=1, b=3, results return = 3
                //a=3, b=5, results return = 15
                //a=15, b=7, results return = 105
                .reduce(1, (a,b) -> a*b);
    }

    public static Optional<Integer> performMultiplicationWithoutIdentity(List<Integer> numbers) {
        return numbers.stream()
                .reduce((a,b) -> a*b);
    }
    static void main() {
        List<Integer> numbers = Arrays.asList(1,3,5,7);
        System.out.println("--Non Empty List--");
        System.out.println("Multiplication With Identity = " + performMultiplication(numbers));
        Optional<Integer> res = performMultiplicationWithoutIdentity(numbers);
        System.out.println("Multiplication Without Identity = " +  res);

        if(res.isPresent())
            System.out.println("Multiplication Without Identity = " + res);
        else
            System.out.println("Result Empty!!");
        System.out.println("--Non Empty List--");
        List<Integer> numbers1 = Arrays.asList();
        System.out.println("Multiplication With Identity = " + performMultiplication(numbers1));
        Optional<Integer> res1 = performMultiplicationWithoutIdentity(numbers1);
        System.out.println("Multiplication Without Identity = " +  res1);

        if(res1.isPresent())
            System.out.println("Multiplication Without Identity = " + res1);
        else
            System.out.println("Result Empty!!");
    }
}
