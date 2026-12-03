package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Predicate;

public class BiFunctionalExample {

    static BiFunction<List<Student>, Predicate<Student>, Map<String, Double>> studentBiFunction = (students, studentPredicate) -> {
        Map<String, Double> studentGradeMap = new HashMap<>();

        students.forEach(student -> {
            if (studentPredicate.test(student))
                studentGradeMap.put(student.getName(), student.getGpa());
        });
        return studentGradeMap;
    };

    static void main() {

        System.out.println("Student BiFunction with GradePredicate");
        System.out.println(studentBiFunction.apply(StudentDataBase.getAllStudents(), PredicateStudentExample1.gradePredicate));

        System.out.println("Student BiFunction with GPAPredicate");
        System.out.println(studentBiFunction.apply(StudentDataBase.getAllStudents(), PredicateStudentExample1.gpaPredicate));
    }
}
