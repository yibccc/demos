package com.kira.tab;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author Kira
 * @create 2025-06-19 21:56
 * @SpringBootApplication 表示是springboot项目
 */
@SpringBootApplication
@MapperScan("com.kira.tab.mapper")
public class MainApp {
    public static void main(String[] args) {
        // 启动！
        SpringApplication.run(MainApp.class,args);
    }
}
