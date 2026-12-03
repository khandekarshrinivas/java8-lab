package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.BiConsumer;

public class BiConsumerExample2 {


    public static void nameAndActivities() {
        BiConsumer<String, List<String>> biConsumer = (names, activities) -> {
            System.out.println(names + " : " + activities);
        };

        List<Student> studentList = StudentDataBase.getAllStudents();

        studentList.forEach( student -> biConsumer.accept(student.getName(), student.getActivities()));
    }
    static void main(String[] args) {
        nameAndActivities();
    }
}
