package com.learn.java.lambdas;

public class RunnableLambdaExample {

    static void main() {

        /*
        * Prior to Java8
        * */

        Runnable runnable1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside Runnable 1");
            }
        };

        new Thread(runnable1).start();
        /*
        * Using Java 8 lambdas
        * */
        Runnable runnable2 =  () -> System.out.println("Inside Runnable 2");
        new Thread(runnable2).start();

        new Thread(() -> System.out.println("Inside Runnable 3")).start();
    }
}
