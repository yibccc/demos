package com.kira.java.day03;

import java.util.function.Function;
import java.util.function.IntConsumer;

/**
 * @author Kira
 * @create 2025-08-14 15:49
 */
public class Lambda02 {
    public static void main(String[] args) {

        Integer o = typeConver(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {

                return Integer.parseInt(s);
            }
        });
        System.out.println(o);

        Integer i = typeConver(s -> Integer.parseInt(s));
        System.out.println(i);

        foreachArr(new IntConsumer() {
            @Override
            public void accept(int value) {
                if (value % 2 == 0) {
                    System.out.println(value);
                }
            }
        });

        foreachArr(value -> {
            if (value % 2 == 0) {
                System.out.println(value);
            }
        });
    }

    public static <T> T typeConver(Function<String, T> function) {
        String str = "1235";
        return function.apply(str);
    }

    public static void foreachArr(IntConsumer consumer) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int i : arr) {
            consumer.accept(i);
        }
    }


}
