package com.learn.java.parallelstream;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

public class ParallelStreamExample1 {

    static List<String> sequentialPrintAllActivities(List<Student> students) {
        long startTime = System.currentTimeMillis();
        List<String> activities =  students.stream() // Stream<Student>
                .map(Student::getActivities) // Stream<List<String>>
                .flatMap(List::stream) //Stream<String>
                .distinct()
                .sorted()
                .collect(toList());
        long endTime = System.currentTimeMillis();
        System.out.println("Duration to execute the pipeline in sequential = " + (endTime-startTime));
        return activities;
    }

    static List<String> parallelPrintAllActivities(List<Student> students) {
        long startTime = System.currentTimeMillis();
        List<String> activities =   students.stream() // Stream<Student>
                .parallel()
                .map(Student::getActivities) // Stream<List<String>>
                .flatMap(List::stream) //Stream<String>
                .distinct()
                .sorted()
                .collect(toList());
        long endTime = System.currentTimeMillis();
        System.out.println("Duration to execute the pipeline in parallel = " + (endTime-startTime));
        return activities;
    }

    static void main() {

        sequentialPrintAllActivities(StudentDataBase.getAllStudents());
        parallelPrintAllActivities(StudentDataBase.getAllStudents());

     }
}
