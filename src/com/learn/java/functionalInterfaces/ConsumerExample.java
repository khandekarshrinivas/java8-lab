package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {

    static Consumer<Student> c2 = student -> System.out.println(student);
    static Consumer<Student> c3 = student -> System.out.println(student.getName());
    static Consumer<Student> c4 = student -> System.out.println(student.getActivities());

    public static void getAllStudents() {

        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach(c2);
    }

    public static void printNameAndActivities() {

        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.forEach( s -> c3.andThen(c4).accept(s));

    }

    public static void printNameAndActivitiesCondition() {
        List<Student> studentList = StudentDataBase.getAllStudents();

        studentList.forEach(student -> {
            if(student.getGradeLevel() >= 3 && student.getGpa() >=3.9)
                c3.andThen(c4).accept(student);
        });
    }

    static void main(String[] args) {

        Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());
        c1.accept("Java 8");

        //Prints all Students
        getAllStudents();

        //Print Name and Activities
        printNameAndActivities();

        //print Name and Activities only if GradeLevel > 3 and Gpa >= 3.9
        printNameAndActivitiesCondition();
    }
}
