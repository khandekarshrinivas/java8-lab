package com.learn.java.streams;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

public class StreamMapReduceExample {

    private static Integer noOfNoteBooks () {
        return StudentDataBase.getAllStudents().stream()
                .map(Student::getNoteBooks)
                .reduce(0, Integer::sum); // .reduce(0,(a, b) -> a + b)
    }

    private static Integer noOfNoteBooksWithFilters () {
        return StudentDataBase.getAllStudents().stream()
                .filter(student -> student.getGradeLevel() >= 3)
                .filter(student -> student.getGender().equals("female"))
                .map(Student::getNoteBooks)
                .reduce(0, Integer::sum); // .reduce(0,(a, b) -> a + b)
    }

    static void main() {
        System.out.println("Total Number of Notebooks = " + noOfNoteBooks());
        System.out.println("Total Number of Notebooks, whose Grade>=3 and Gender=female = " + noOfNoteBooksWithFilters());
    }

}
