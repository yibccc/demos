//package com.kira.java.day04;
//
///**
// * @author Kira
// * @create 2025-08-15 14:34
// */
//class A {
//    protected int age;
//    A() {
//        System.out.println("a");
//    }
//
//    A(String name) {
//        System.out.println("a name");
//    }
//}
//
//class B extends A {
//    B() {
//        this("abc");
//        System.out.println("b");
//    }
//
//    B(String name) {
//        int age1 = super.age;
//        System.out.println("b name");
//    }
//
//
////分析有默认的super():
////            main中：B b = new B();会输出什么？
////            a,b name,b
//}
