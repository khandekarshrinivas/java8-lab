package com.learn.java.optional;

import com.learn.java.data.Bike;
import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalMapFlatMapExample {

    static void optionalFilter() {
        Optional<Student> optionalStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        optionalStudent.filter(student -> student.getGpa() >= 3.5)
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

    static void optionalFlatMap() {
        Optional<Student> optionalStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());

        if(optionalStudent.isPresent()) {
            Optional<String> optionalBikeName =  optionalStudent
                    .filter(student -> student.getGpa() >= 3.5)// Optional<Student Optional<Bike>>
                    .flatMap(Student::getBike)
                    .map(Bike::getName);
            optionalBikeName.ifPresent(s -> System.out.println("Bike Name is " + s));
        }
    }

    static void main() {
        System.out.println("Optional Filter");
        optionalFilter();

        System.out.println("Optional Map");
        optionalMap();

        System.out.println("Optional FlatMap");
        optionalFlatMap();
    }
}
