package com.learn.java.optional;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalMapFlatMapExample {

    static void optionalFilter() {
        Optional<Student> optionalStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        optionalStudent.filter(student -> student.getGpa() >= 5.5)
                .ifPresent(student -> System.out.println(student));
    }

    static void optionalMap() {
        Optional<Student> optionalStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());

        if(optionalStudent.isPresent()) {
            Optional<String> optionalString =  optionalStudent.filter(student -> student.getGpa() >= 3.5)
                    .map(student -> student.getName());
            System.out.println(optionalString.get());
        }
    }

    static Optional<String> empty() {
        return Optional.empty();
    }

    static void main() {
        optionalFilter();
        optionalMap();
    }
}
