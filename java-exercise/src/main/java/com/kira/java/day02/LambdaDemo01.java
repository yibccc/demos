package com.kira.java.day02;

import java.util.function.IntBinaryOperator;

/**
 * @author Kira
 * @create 2025-08-13 23:19
 */
public class LambdaDemo01 {
    public static void main(String[] args) {
        new Thread(() -> System.out.println("111")).start();

        int i = calNum((left, right) -> left + right);
        System.out.println(i);
    }

    public static int calNum(IntBinaryOperator operator){
        int a = 10;
        int b = 11;
        return operator.applyAsInt(a,b);
    }
}
