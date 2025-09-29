package com.kira.day01;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/**
 * @author Kira
 * @create 2025-09-28 23:34
 * @description:
 */
public class IO {
    public static void main(String[] args) {
        try (InputStream stream = IO.class.getResourceAsStream("test.txt")) {
            System.out.println(stream.available());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
