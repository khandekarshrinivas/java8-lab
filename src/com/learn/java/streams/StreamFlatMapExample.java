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
                .collect(toList());
    }


    public static List<String> printUniqueStudentActivities(List<Student> students) {
        return students.stream()
                .map(Student::getActivities)
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .collect(toList());
    }

    public static long getStudentActivitiesCount(List<Student> students)  {
        return students.stream()
                .map(Student::getActivities)
                .flatMap(List::stream)
                .distinct()
                .count();
    }
    public static Map<String, Long> getStudentActivitiesGroupCount(List<Student> students)  {
        return students.stream()
                .map(Student::getActivities)
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
    }

    static void main() {
        List<Student> students = StudentDataBase.getAllStudents();
        System.out.println("Student Activities : " + printAllActivities(students));
        System.out.println("Unique Student Activities : " + printUniqueStudentActivities(students));
        System.out.println("Unique Student Activities Count : " + getStudentActivitiesCount(students));
        System.out.println("Student Activities And Their Count : " + getStudentActivitiesGroupCount(students));
    }
}
