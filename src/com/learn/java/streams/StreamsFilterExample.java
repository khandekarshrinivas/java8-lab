package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsFilterExample {

    public static List<Student> filterStudentsByGender(List<Student> students) {
        return students.stream()
                .filter( student -> student.getGender().equals("female"))
                .collect(Collectors.toList());
    }

    public static List<Student> filterStudentsWithHighGpaANdGrade(List<Student> students) {
        return students.stream()
                .filter(student -> student.getGpa() >3.5)
                .filter(student -> student.getGradeLevel() >= 3)
                .collect(Collectors.toList());
    }

    static void main() {
        List<Student> students = StudentDataBase.getAllStudents();
        System.out.println("Filter Students By female gender = " );
        filterStudentsByGender(students).forEach(System.out::println);

        System.out.println("Filter Students By GPA = " );
        filterStudentsWithHighGpaANdGrade(students).forEach(System.out::println);
    }
}
