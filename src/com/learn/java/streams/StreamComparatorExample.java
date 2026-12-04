package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class StreamComparatorExample {

    public static List<Student> sortStudentsByName(List<Student> students) {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(toList());
    }

    public static List<Student> sortStudentsByGpa(List<Student> students) {
        return students.stream()
                .sorted(Comparator.comparing(Student::getGpa))
                .collect(toList());
    }

    public static List<Student> sortStudentsByGradeDESC(List<Student> students) {
        return students.stream()
                .sorted(Comparator.comparing(Student::getGradeLevel).reversed())
                .collect(toList());
    }

    static void main() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        System.out.println("Students Sort by Name : ");
        sortStudentsByName(studentList).forEach(System.out::println);

        System.out.println("Students Sort by GPA : ");
        sortStudentsByGpa(studentList).forEach(System.out::println);

        System.out.println("Students Sort by Grade DESC : ");
        sortStudentsByGradeDESC(studentList).forEach(System.out::println);
    }
}
