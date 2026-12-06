package com.learn.java.stream.terminal;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.Set;

import static java.util.stream.Collectors.*;

public class StreamMappingExample {


    public static List<String> mappingNamestoList() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(mapping(Student::getName, toList()));
    }

    public static Set<String> mappingNamestoSet() {
        return StudentDataBase.getAllStudents()
                .stream()
                .collect(mapping(Student::getName, toSet()));
    }



    static void main() {

        System.out.println("Mapping Names to List: " + mappingNamestoList());

        System.out.println("Mapping Names to Set: " + mappingNamestoSet());

    }
}
