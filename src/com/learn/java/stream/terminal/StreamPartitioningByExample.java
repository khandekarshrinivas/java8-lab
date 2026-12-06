package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toSet;


public class StreamPartitioningByExample {


    public static Map<Boolean, List<Student>> partitioningBy_1() {
        Predicate<Student> gpaPredicate = student -> student.getGpa() >= 3.8;
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.partitioningBy(gpaPredicate));
    }

    public static Map<Boolean, Set<Student>> partitioningBy_2() {
        Predicate<Student> gpaPredicate = student -> student.getGpa() >= 3.8;
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(
                        Collectors.partitioningBy(gpaPredicate,
                        toSet())
                );
    }

    static void main() {

        System.out.println();
        System.out.println("Partitioningby with 1 argument: " + partitioningBy_1());

        System.out.println();
        System.out.println("PartitioningBy with 2 arguments: " + partitioningBy_2());
    }
}
