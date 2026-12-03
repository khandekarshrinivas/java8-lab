package com.learn.java.lambdas;

import java.util.function.Consumer;

public class LambdaVariableExample1 {

    static void main() {
        int i = 0;
        Consumer<Integer> c1 = i1 -> {
            System.out.println("Value is : "+ i1);
        };
    }
}
