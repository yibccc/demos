package com.kira.java.day14;

import lombok.extern.slf4j.Slf4j;

import java.io.*;

/**
 * @author Kira
 * @create 2025-09-28 22:52
 * @description:
 */
@Slf4j
public class IO {

    public static void main(String[] args) throws IOException {
        try (InputStream file = IO.class.getClassLoader().getResourceAsStream("test.txt")) {
            if (file != null) {
                System.out.println("可读取字节" + file.available());
                int content;
                long skip = file.skip(2);
                System.out.println("The actual number of bytes skipped:" + skip);
                System.out.println("The content read from file:");
                while(-1 != (content = file.read())){
                    System.out.println((char) content);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        BufferedInputStream stream = new BufferedInputStream(new FileInputStream("D:\\cherry-memory\\a.txt"));
        System.out.println(stream.available());
        String result = new String(stream.readAllBytes());
        System.out.println(result);
    }



}
