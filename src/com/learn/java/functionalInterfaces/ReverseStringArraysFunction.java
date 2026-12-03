package com.learn.java.functionalInterfaces;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class ReverseStringArraysFunction {

    static Function<String, String> reverseString = str -> {
        return new StringBuilder(str).reverse().toString();
    };

    static Function<List<String>, List<String>> reverseList = list -> {
        return list.stream().sorted(Comparator.reverseOrder()).toList();
    };
    static Function<List<String>, List<String>> reverseElementsAndList = list -> {
        return list.stream().sorted(Comparator.reverseOrder()).map(reverseString).toList();
    };

    static void main() {

        List<String> fruits = Arrays.asList("Apple", "Banana", "Blueberry", "Cherry");
        System.out.println("List of Fruits : " + fruits);

        List<String> reverseFruitList = reverseList.apply(fruits);
        System.out.println("List of Fruits after reversing the list : " + reverseFruitList);

        List<String> reverseFruitNames = fruits.stream().map(item -> reverseString.apply(item)).toList();
        System.out.println("List of Fruits after reversing the Names in the List : " + reverseFruitNames);

        List<String> reverseFruitNamesAndList = reverseElementsAndList.apply(fruits);
        System.out.println("List of Fruits after reversing the Names and the List : " + reverseFruitNamesAndList);
    }
}
