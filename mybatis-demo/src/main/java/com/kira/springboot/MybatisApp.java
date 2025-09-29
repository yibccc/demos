package com.kira.springboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

/**
 * @author Kira
 * @create 2025-06-19 21:56
 * @SpringBootApplication 表示是springboot项目
 */
@SpringBootApplication
@MapperScan("com.kira.springboot.mapper")
public class MybatisApp {
    public static void main(String[] args) {
        // 启动！
        SpringApplication.run(MybatisApp.class,args);
    }
}
