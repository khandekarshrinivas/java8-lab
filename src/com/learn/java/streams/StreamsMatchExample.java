package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

public class StreamsMatchExample {

    public static boolean allMatch(double gpa) {
        return StudentDataBase.getAllStudents().stream()
                .allMatch( student -> student.getGpa() >= gpa);
    }

    public static boolean anyMatch(double gpa) {
        return StudentDataBase.getAllStudents().stream()
                .anyMatch( student -> student.getGpa() >= gpa);
    }

    public static boolean noneMatch(double gpa) {
        return StudentDataBase.getAllStudents().stream()
                .noneMatch( student -> student.getGpa() >= gpa);
    }

    static void main() {

        System.out.println("Result of AllMatch with 3.9 gpa is " + allMatch(3.9));
        System.out.println("Result of AllMatch with 3.5 gpa is " + allMatch(3.5));


        System.out.println("Result of AnyMatch with 3.9 gpa is " + anyMatch(3.9));
        System.out.println("Result of AnyMatch with 5.0 gpa is " + anyMatch(5.0));

        System.out.println("Result of NoneMatch with 4.1 gpa is " + noneMatch(4.1));
        System.out.println("Result of NoneMatch with 4.0 gpa is " + noneMatch(4.0));

    }
}
