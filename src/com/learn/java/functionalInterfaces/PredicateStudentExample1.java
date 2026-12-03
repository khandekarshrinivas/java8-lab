package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.Predicate;

public class PredicateStudentExample1 {

    public static Predicate<Student> gradePredicate = s -> s.getGradeLevel() >= 3;
    public static Predicate<Student> gpaPredicate = s -> s.getGpa() >= 3.9;

    public static void filterStudentsByGrade() {
        System.out.println("Filter Students By Grade:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (gradePredicate.test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void filterStudentsByGpa() {
        System.out.println("Filter Students By Gpa:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (gradePredicate.and(gpaPredicate).test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void filterStudentsByGradeAndGpa() {
        System.out.println("Filter Students By Grade And Gpa:");
        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(student -> {
            if (gradePredicate.and(gpaPredicate).test(student)) {
                System.out.println(student);
            }
        });
    }

    static void main() {
        filterStudentsByGrade();
        filterStudentsByGpa();
        filterStudentsByGradeAndGpa();
    }
}
