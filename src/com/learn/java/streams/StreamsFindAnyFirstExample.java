package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Optional;

public class StreamsFindAnyFirstExample {

    public static Optional<Student> findAnyStudent(List<Student> students) {
        return students.stream()
                .filter(student -> student.getGpa() >= 3.9)
                .findAny();
    }

    public static Optional<Student> findFirstStudent(List<Student> students) {
        return students.stream()
                .filter(student -> student.getGpa() >= 3.9)
                .findFirst();
    }

    static void main() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        Optional<Student> studentOpt = findAnyStudent(studentList);
        if (studentOpt.isPresent())
            System.out.println("Found the Student : " + studentOpt.get());
        else
            System.out.println("Student Not Found!!");

        Optional<Student> studentFirstOpt = findFirstStudent(studentList);
        if (studentFirstOpt.isPresent())
            System.out.println("Found the Student : " + studentFirstOpt.get());
        else
            System.out.println("Student Not Found!!");

    }
}
