package com.learn.java.lambdas;

import java.util.function.Consumer;

public class LambdaVariableExample2 {

    static int value = 4;
    static void main() {
        int i = 4;
        Consumer<Integer> c1 = i1 -> {
            System.out.println("Value is : "+ (i1+i));
        };
        c1.accept(4);

        Consumer<Integer> c2 = i2 -> {
            value++;
            System.out.println("Value is : "+ (i2+value));
        };
        c2.accept(4);
    }

}
