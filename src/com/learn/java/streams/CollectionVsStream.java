package com.learn.java.streams;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.stream.Stream;

public class CollectionVsStream {

    static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Adam");
        names.add("Jim");
        names.add("Jenny");

        //Can traverse n number of times
        for (String name : names)
            System.out.println(name);
        for (String name : names)
            System.out.println(name);

        names.remove(0);

        //Can traverse only once number of times
        Stream<String> namesStream = names.stream();
        namesStream.forEach(System.out::println);

        //Throws IllegalStateException
        namesStream.forEach(System.out::println);
    }
}
