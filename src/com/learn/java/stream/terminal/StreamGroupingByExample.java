package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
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

    public static Map<Integer, Integer> twoLevelGrouping_2() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(Collectors.groupingBy(Student::getGradeLevel,
                        Collectors.summingInt(Student::getNoteBooks)));
    }



    static void main() {

        System.out.println("Group of Students Based On Gender: " + groupStudentsBasedOnGender());

        System.out.println();
        System.out.println("Group of Students Based On GPA: " + customizedGroupStudentsBasedOnGpa());

        System.out.println();
        System.out.println("Two Level Grouping: " + twoLevelGrouping_1());

        System.out.println();
        System.out.println("Two Level Grouping: " + twoLevelGrouping_2());

    }
}
