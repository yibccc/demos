package com.kira.java.day05;

import java.util.Arrays;

/**
 * @author Kira
 * @create 2025-08-18 16:34
 */
public class OOP1 {
    public static void main(String[] args) {
        int[][] miGong = new int[8][7];
        for (int i = 0; i < 7; i++) {
            miGong[0][i] = 1;
            miGong[7][i] = 1;
        }
        for (int i = 0; i < 6; i++) {
            miGong[i][0] = 1;
            miGong[6][0] = 1;
        }
        miGong[3][1] = 1;
        miGong[3][2] = 1;
        System.out.println("===迷宫===");
        for (int[] ints : miGong) {
            for (int anInt : ints) {
                System.out.print(anInt+" ");
            }
            System.out.println();
        }
    }
}
