package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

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



    static void main() {

        System.out.println("Group of Students Based On Gender: " + groupStudentsBasedOnGender());

        System.out.println("Group of Students Based On GPA: " + customizedGroupStudentsBasedOnGpa());

    }
}
