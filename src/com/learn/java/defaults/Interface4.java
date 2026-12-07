package com.learn.java.defaults;

public interface Interface4 extends Interface2 {

    default void methodA(){

        System.out.println("Inside Method A" + Interface1.class);
    }
}
