package com.learn.java.optional;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalOfEmptyNullableExample {

    static Optional<String> ofNullable() {
        Optional<String> optionalString = Optional.ofNullable("Hello World");
        return optionalString;
    }

    static Optional<String> of() {
        Optional<String> optionalString = Optional.of("Hello World");
        return optionalString;
    }

    static Optional<String> empty() {
        return Optional.empty();
    }

    static void main() {
        Optional<String> optionalString = ofNullable();
        System.out.println("ofNullable = " + optionalString);
        System.out.println("ofNullable = " + optionalString.get());

        Optional<String> optionalString1 = of();
        System.out.println("of = " + optionalString1);
        System.out.println("of = " + optionalString1.get());

        Optional<String> optionalString2 = empty();
        System.out.println("empty = " + optionalString2);
    }
}
