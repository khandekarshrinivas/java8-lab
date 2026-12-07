package com.learn.java.optional;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalExample {

    static String getStudentName() {
       Student student =  StudentDataBase.studentSupplier.get();
       if (student != null) {
          return student.getName();
       }
       return null;
    }

    static Optional<String> getStudentNameOptional() {
         Optional<Student> studentOptional= Optional.ofNullable(StudentDataBase.studentSupplier.get());
         if(studentOptional.isPresent()) {
             return studentOptional.map(Student::getName);
         }
         return Optional.empty();
    }

    static void main() {
        String name = getStudentName();
        if(name != null) {
            System.out.println("Length of the Student Name : " + name.length());
        } else {
            System.out.println("Name not found");
        }

        Optional<String> stringOptional = getStudentNameOptional();
        if(stringOptional.isPresent()) {
            System.out.println("Length of the Student Name: " + stringOptional.get().length());
        } else {
            System.out.println("Name not found");
        }
    }
}
