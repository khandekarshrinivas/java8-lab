package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import static java.util.stream.Collectors.joining;

public class StreamJoiningExample {


    public static String joining_1() {
        return StudentDataBase.getAllStudents()
                .stream()
                .map(Student::getName)
                .collect(joining());
    }

    public static String joining_2() {
        return StudentDataBase.getAllStudents()
                .stream()
                .map(Student::getName)
                .collect(joining( "-"));
    }

    public static String joining_3() {
        return StudentDataBase.getAllStudents()
                .stream()
                .map(Student::getName)
                .collect(joining( "-", "(", ")"));
    }


    static void main() {

        System.out.println("Joining-1 : " + joining_1());

        System.out.println("Joining-2 : " + joining_2());

        System.out.println("Joining-3 : " + joining_3());

    }
}
