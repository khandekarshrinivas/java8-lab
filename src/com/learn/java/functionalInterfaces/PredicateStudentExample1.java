package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.Predicate;

public class PredicateStudentExample1 {

    public static Predicate<Student> p1 = s -> s.getGradeLevel() >= 3;
    public static Predicate<Student> p2 = s -> s.getGpa() >= 3.9;

    public static void filterStudentsByGrade() {
        System.out.println("Filter Students By Grade:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (p1.test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void filterStudentsByGpa() {
        System.out.println("Filter Students By Gpa:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (p1.and(p2).test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void filterStudentsByGradeAndGpa() {
        System.out.println("Filter Students By Grade And Gpa:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (p1.and(p2).test(student)) {
                System.out.println(student);
            }
        });
    }

    static void main(String[] args) {
        filterStudentsByGrade();
        filterStudentsByGpa();
        filterStudentsByGradeAndGpa();
    }
}
