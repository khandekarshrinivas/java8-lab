package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

public class BiPredicateExample {

    BiPredicate<Integer, Double> biPredicate = (grade, gpa) -> grade >= 3 && gpa >= 3.9;

    BiConsumer<String, List<String>> studentListBiConsumer = (name, activities) -> {
        System.out.println(name + " : " + activities);
    };

    Consumer<Student> studentConsumer = student -> {
        if(biPredicate.test(student.getGradeLevel(), student.getGpa()))
            studentListBiConsumer.accept(student.getName(), student.getActivities());
    };

    public void printNamesAndActivities(List<Student> studentList) {
        studentList.forEach(student -> {
            studentConsumer.accept(student);
        });
    }


    static void main(String[] args) {

        List<Student> studentList = StudentDataBase.getAllStudents();
        new PredicateAndConsumerExample().printNamesAndActivities(studentList);

    }

}
