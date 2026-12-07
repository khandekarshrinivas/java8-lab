package com.learn.java.defaults;

public class ClientExample implements Interface1, Interface2, Interface3 {

    static void main() {
        ClientExample client = new ClientExample();
        client.methodA();;
        client.methodB();
        client.methodC();
    }
}
