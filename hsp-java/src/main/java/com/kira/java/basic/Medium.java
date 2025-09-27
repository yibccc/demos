package com.kira.java.basic;

/**
 * @author Kira
 * @create 2025-08-07 19:06
 */
public class Medium {
    public static void main(String[] args) {

        MyInterface myInterface = new MyInterfaceImpl();
        myInterface.defaultMethod();
        System.out.println("------------");
        MyInterface.staticMethod();
    }
}
