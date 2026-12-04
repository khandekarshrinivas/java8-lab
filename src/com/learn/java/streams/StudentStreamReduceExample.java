package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Optional;

public class StudentStreamReduceExample {

    public static Optional<Student> getHighestGpaStudents(List<Student> students) {

        return students.stream()
                .reduce((s1, s2) -> {
                    if (s1.getGpa() > s2.getGpa()) {
                        return s1;
                    } else {
                        return s2;
                    }
                });
    }

    static void main() {

        List<Student> students = StudentDataBase.getAllStudents();
        Optional<Student> studentOpt = getHighestGpaStudents(students);
        if (studentOpt.isPresent())
            System.out.println("highest SPA Student = " + studentOpt.get());
        else
            System.out.println("No Student Present!!");

    }
}
