package com.learn.java.methodreference;

import java.util.function.Function;

public class FunctionMethodReferenceExample {

    static Function<String, String> upperCaseMLambda = s -> s.toUpperCase();
    static Function<String, String> upperCaseMethodRef = String::toUpperCase;
    static void main() {
        System.out.println(upperCaseMLambda.apply("java 8"));
        System.out.println(upperCaseMethodRef.apply("java 8"));
    }
}
