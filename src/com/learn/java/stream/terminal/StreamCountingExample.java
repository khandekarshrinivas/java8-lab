package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.stream.Collectors;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.joining;

public class StreamCountingExample {


    public static long count() {
        return StudentDataBase.getAllStudents()
                .stream()
                .filter( student -> student.getGpa() >= 3.9)
                .collect(counting());

    }


    static void main() {

        System.out.println("Counting : " + count());


    }
}
