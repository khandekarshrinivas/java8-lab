package com.learn.java.imperativevsdeclarative;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ImperativeVsDeclarativeExample2 {

    public static void main(String[] args) {

        /*
         * Imperative - 'how' style of programming
         * */

        List<Integer> integerList = Arrays.asList(1,2,3,3,4,5,5,6,7,8,8,9,9,10,10,0,0,0,0);

        List<Integer> uniqueList = new ArrayList<>();

        for (Integer integer : integerList) {
            if(!uniqueList.contains(integer))
                uniqueList.add(integer);
        }

        System.out.println("Unique List : " + uniqueList);

        /*
         * Declarative - 'what' style of programming
         * */
        List<Integer> uniqueList1 =integerList.stream()
                .distinct()
                .toList();
        System.out.println("Unique List : " + uniqueList1);







    }
}
