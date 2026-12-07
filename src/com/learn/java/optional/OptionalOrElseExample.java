package com.learn.java.optional;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalOrElseExample {

    static String optionalOrElse() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElse("Default");
        return name;
    }

    static String optionalOrElse1() {
        Optional<Student> studentOptional = Optional.ofNullable(null);
        String name = studentOptional.map(Student::getName).orElse("Default");
        return name;
    }


    static String optionalOrElseGet() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElseGet(() -> "Default");
        return name;
    }

    static String optionalOrElseThrow() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElseThrow(() -> new RuntimeException("Name Not Found"));
        return name;
    }
    static String optionalOrElseThrow1() {
        Optional<Student> studentOptional = Optional.ofNullable(null);
        String name = studentOptional.map(Student::getName).orElseThrow(() -> new RuntimeException("Name Not Found"));
        return name;
    }


    static void main() {
        String name = optionalOrElse();
        System.out.println("Optional orElse = " + name);

        String name1 = optionalOrElse1();
        System.out.println("Optional orElse with null = " + name1);

        String name2 = optionalOrElseGet();
        System.out.println("Optional orElseGet = " + name2);

        String name3 = optionalOrElseThrow();
        System.out.println("Optional orElseThrow = " + name3);

        String name4 = optionalOrElseThrow1();
        System.out.println("Optional orElseThrow = " + name4);
    }
}
