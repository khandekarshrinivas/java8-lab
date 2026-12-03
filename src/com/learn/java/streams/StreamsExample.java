package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamsExample {
    static void main() {

        System.out.println("Streams without Filter");
        Map<String, List<String>> studentMap = StudentDataBase.getAllStudents().stream()
                .collect(Collectors.toMap(Student::getName, Student::getActivities));
        System.out.println(studentMap);

        System.out.println("Streams using Filter");
        Predicate<Student> studentGradePredicate = student -> student.getGradeLevel() >= 3;
        Predicate<Student> studentGpaPredicate = student -> student.getGpa() >= 3.9;
        Map<String, List<String>> studentMap1 = StudentDataBase.getAllStudents().stream()
                .filter(studentGradePredicate.and(studentGpaPredicate))
                .collect(Collectors.toMap(Student::getName, Student::getActivities));
        System.out.println(studentMap1);


    }
}
