package com.learn.java.streams;

import com.learn.java.data.Student;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamMinMaxExample {


    public static Optional<Integer> findMaxValue(List<Integer> integerList) {

        return integerList.stream().max((a,b) -> a.compareTo(b));

    }

    public static Optional<Integer> findMinValue(List<Integer> integerList) {

        return integerList.stream().min((a,b) -> a.compareTo(b));

    }

    static void main() {
        List<Integer> integerList = Arrays.asList(6,7,8,9,10);

        Optional<Integer> maxOpt = findMaxValue(integerList);
        if (maxOpt.isPresent())
            System.out.println("Maximum Number in the List is : " + maxOpt.get());
        else
            System.out.println("Input List is empty!!");

        Optional<Integer> maxOpt1 = findMaxValue(List.of());
        if (maxOpt1.isPresent())
            System.out.println("Maximum Number in the List is : " + maxOpt1.get());
        else
            System.out.println("Input List is empty!!");

        Optional<Integer> minOpt = findMinValue(integerList);
        if (minOpt.isPresent())
            System.out.println("Minimum Number in the List is : " + minOpt.get());
        else
            System.out.println("Input List is empty!!");

        Optional<Integer> minOpt1= findMinValue(List.of());
        if (minOpt1.isPresent())
            System.out.println("Minimum Number in the List is : " + minOpt1.get());
        else
            System.out.println("Input List is empty!!");




    }
}
