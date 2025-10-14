package com.kira.java.day16;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

/**
 * @author Kira
 * @create 2025-10-09 15:01
 * @description: 要求: 请使用 FileInputStream 读取 hello.txt 文件，
 * 并将文件内容显示到控制台
 */
public class IO {
    public static void main(String[] args) {
        String path = "D:\\cherry-memory\\a.txt";
        // 一次读取一个字符
        int readData = 0;
        // 一次读取一组
        byte[] readData01 = new byte[8];
        try (FileInputStream stream = new FileInputStream(path)) {
//            while((readData = stream.read()) != -1){
//                System.out.println((char) readData);
//            }
//            while ((readData = stream.read(readData01)) != -1){
//                System.out.println(new String(readData01,0,readData));
//            }
            byte[] bytes = stream.readAllBytes();
            System.out.println(new String(bytes));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
