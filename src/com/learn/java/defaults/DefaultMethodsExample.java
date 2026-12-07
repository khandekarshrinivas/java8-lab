package com.learn.java.defaults;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DefaultMethodsExample {

    public static void main(String[] args) {

        List<String> stringList = Arrays.asList("Adam","Jenny","Alex","Dan","Mike","Eric");

        System.out.println("Before Java 8");
        Collections.sort(stringList);
        System.out.println("Sorted list using Collections.Sort() : " + stringList);


        System.out.println("After Java 8");
        stringList.sort(Comparator.naturalOrder());
        System.out.println("Sorted list using List.Sort() : " + stringList);

        stringList.sort(Comparator.reverseOrder());
        System.out.println("Sorted list using List.Sort() reverse : " + stringList);
    }
}
