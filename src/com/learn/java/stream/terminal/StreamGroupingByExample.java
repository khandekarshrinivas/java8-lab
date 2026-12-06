package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.*;
import java.util.stream.Collectors;


public class StreamGroupingByExample {


    public static Map<String, List<Student>> groupStudentsBasedOnGender() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGender));
    }

    public static Map<String, List<Student>> customizedGroupStudentsBasedOnGpa() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(student -> student.getGpa() >= 3.8 ? "OUTSTANDING" : "AVERAGE"));
    }

    public static Map<Integer, Map<String, List<Student>>> twoLevelGrouping_1() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGradeLevel,
                        Collectors.groupingBy(student -> student.getGpa() >= 3.8 ? "OUTSTANDING" : "AVERAGE")));
    }

    public static Map<String, Integer> twoLevelGrouping_2() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGender,
                        Collectors.summingInt(Student::getNoteBooks)));
    }

    public static Map<String, Set<Student>> threeArgumentGroupingBy_1() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGender,
                        LinkedHashMap::new,
                        Collectors.toSet())
                );
    }

    public static Map<Integer, Student> calculateTopGpa() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGradeLevel,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Student::getGpa)),
                                Optional::get
                        )
                ));
    }

    public static Map<Integer, Student> calculateLeastGpa() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGradeLevel,
                        Collectors.collectingAndThen(
                                Collectors.minBy(Comparator.comparing(Student::getGpa)),
                                Optional::get
                        )
                ));
    }



    static void main() {

        System.out.println("Group of Students Based On Gender: " + groupStudentsBasedOnGender());

        System.out.println();
        System.out.println("Group of Students Based On GPA: " + customizedGroupStudentsBasedOnGpa());

        System.out.println();
        System.out.println("Two Level Grouping: " + twoLevelGrouping_1());

        System.out.println();
        System.out.println("Two Level Grouping: " + twoLevelGrouping_2());

        System.out.println();
        System.out.println("Three Argument Grouping: " + threeArgumentGroupingBy_1());

        System.out.println();
        System.out.println("Calculate Top Gpa in every grade level: " + calculateTopGpa());

        System.out.println();
        System.out.println("Calculate Least Gpa in every grade level: " + calculateLeastGpa());
    }
}
