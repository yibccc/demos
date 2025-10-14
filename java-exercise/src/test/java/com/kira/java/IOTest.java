package com.kira.java;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * @author Kira
 * @create 2025-10-10 18:14
 * @description:
 */
public class IOTest {

    private final String PATH_1 = "D:\\cherry-memory\\a.txt";
    private final String PATH_2 = "E:\\a.txt";
    private final String PATH_3 = "D:\\cherry-memory\\aroma.jpg";
    private final String PATH_4 = "E:\\aroma.jpg";


    @Test
    public void testIO01(){
        String str = "yibccc";

        try (FileOutputStream fileOutputStream = new FileOutputStream(PATH_1,true)) {
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testIO02() throws IOException {
        try (FileInputStream stream = new FileInputStream(PATH_1);
             FileOutputStream fileOutputStream = new FileOutputStream(PATH_2, true)) {
            int readData;
            byte[] bytes = new byte[32];
            while ((readData = stream.read(bytes)) != -1) {
                fileOutputStream.write(bytes, 0, readData);
            }
        }
    }

    @Test
    public void testIO03(){
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(PATH_1))) {
            String line;
            while((line = bufferedReader.readLine()) != null){
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testIO04(){
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(PATH_1,true))) {
            String str = "kiraaroma";
            bufferedWriter.write(str);
            bufferedWriter.newLine();
            bufferedWriter.write("nihao");
            bufferedWriter.write("你好");
            bufferedWriter.newLine();
            bufferedWriter.write('!');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testIO05() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATH_2,true));
             BufferedReader reader = new BufferedReader(new FileReader(PATH_1))) {
            String readLine;
            while ((readLine = reader.readLine()) != null){
                writer.write(readLine);
                writer.newLine();
            }
        }
    }

    @Test
    public void testIO06(){

        try (
                BufferedInputStream inputStream = new BufferedInputStream(new FileInputStream(PATH_3));
                BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(PATH_4))
        ) {
            byte[] bytes = new byte[1024];
            int readData = 0;
            while((readData = inputStream.read(bytes)) != -1){
                outputStream.write(bytes,0,readData);
                System.out.println("读取一行");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }



}
