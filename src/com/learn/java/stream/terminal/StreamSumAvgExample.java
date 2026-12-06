package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;


public class StreamSumAvgExample {


    public static int summingIntExample() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.summingInt(Student::getNoteBooks));
    }

    public static double averagingIntExample() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.averagingInt(Student::getNoteBooks));
    }



    static void main() {

        System.out.println("Total no of all the books: " + summingIntExample());

        System.out.println("Average no of all the books: " + averagingIntExample());

    }
}
