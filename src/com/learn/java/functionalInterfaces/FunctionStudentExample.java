package com.learn.java.functionalInterfaces;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionStudentExample {

    static Predicate<Student> p1 = s -> s.getGradeLevel() >= 3;
    static Function<List<Student>, Map<String, Double>> studentFunction = studentList -> {
        Map<String, Double> studentGradeMap = new HashMap<>();
        studentList.forEach( student -> {
            if(p1.test(student)) studentGradeMap.put(student.getName(), student.getGpa());
        });
        return studentGradeMap;
    };

    static void main() {
        List<Student> studentList = StudentDataBase.getAllStudents();
        Map<String, Double> studentGradeMap = studentFunction.apply(studentList);
        System.out.println(studentGradeMap);
    }
}
