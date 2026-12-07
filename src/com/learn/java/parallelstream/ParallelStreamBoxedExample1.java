package com.learn.java.parallelstream;

import com.learn.java.data.Student;
import com.learn.java.data.StudentDataBase;

import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

public class ParallelStreamBoxedExample1 {

    static int sequentialSum(List<Integer> integerList) {

        long startTime = System.currentTimeMillis();
        int sum = integerList.stream()
                .reduce(0,(x, y) -> x+y);
        long endTime = System.currentTimeMillis();
        System.out.println("Duration to execute the pipeline in sequential = " + (endTime-startTime));
        return sum;
    }

    static int parallelSum(List<Integer> integerList) {

        long startTime = System.currentTimeMillis();
        int sum = integerList.parallelStream()
                .reduce(0,(x, y) -> x+y);
        long endTime = System.currentTimeMillis();
        System.out.println("Duration to execute the pipeline in sequential = " + (endTime-startTime));
        return sum;
    }

    static void main() {

        List<Integer> integerList = IntStream.rangeClosed(1, 10000)
                .boxed()
                .collect(toList());

        sequentialSum(integerList);
        parallelSum(integerList);

     }
}
