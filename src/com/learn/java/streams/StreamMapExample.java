package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamMapExample {

    static List<String> namesListUpperCase(List<Student> students){
        return students.stream() // Stream<Student>
                .map(Student::getName) //Stream<String>
                .map(String::toUpperCase) // Stream<String> -> upperCase operation on each input
                .collect(Collectors.toList()); // List<String>
    }

    static Set<String> namesSetUpperCase(List<Student> students){
        return students.stream() // Stream<Student>
                .map(Student::getName) //Stream<String>
                .map(String::toUpperCase) // Stream<String> -> upperCase operation on each input
                .collect(Collectors.toSet()); // Set<String>
    }

    static Map<String, Integer> namesLengthMap(List<Student> students){
        return students.stream() // Stream<Student>
                .map(Student::getName) //Stream<String>
                .map(String::toUpperCase) // Stream<String> -> upperCase operation on each input
                .collect(Collectors.toMap(s -> s, s -> s.length())); // Map<String, Integer>
    }

    static void main() {
        System.out.println("namesUpperCase List : " + namesListUpperCase(StudentDataBase.getAllStudents()));
        System.out.println("namesUpperCase Set : " + namesSetUpperCase(StudentDataBase.getAllStudents()));
        System.out.println("namesLengthMap : " + namesLengthMap(StudentDataBase.getAllStudents()));
    }
}
