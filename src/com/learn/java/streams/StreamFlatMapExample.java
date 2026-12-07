package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;

public class StreamFlatMapExample {

    static List<String> printAllActivities(List<Student> students) {
        return students.stream() // Stream<Student>
                .map(Student::getActivities) // Stream<List<String>>
                .flatMap(List::stream) //Stream<String>
                .distinct()
                .sorted()
                .collect(toList());
    }


    static void main() {
        List<Student> students = StudentDataBase.getAllStudents();
        System.out.println("Student Activities : " + printAllActivities(students));
    }
}
