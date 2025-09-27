package com.kira.java.day13;

/**
 * @author Kira
 * @create 2025-09-19 13:33
 */
public class Father {
    private int age;
    private String name;

    private Father(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public void sout(){
        System.out.println("hi!");
    }
}
