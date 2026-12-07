package com.learn.java.optional;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalPresentExample {

    static String isPresent() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElse("Default");
        return name;
    }


    static void main() {


        Optional<String> optionalString = Optional.ofNullable("Hello Optional");

        System.out.println("Optional isPresent = " + optionalString.isPresent());
        System.out.println("Optional isPresent = " + optionalString);
        if(optionalString.isPresent()) {
            System.out.println(optionalString.get());
        }

        System.out.println("Optional ifPresent");
        optionalString.ifPresent(s -> System.out.println(s));
    }
}
