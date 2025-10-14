package com.kira.java.day06;


import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author Kira
 * @create 2025-08-25 14:40
 */
public class OOP {

    // 定义一个Person类{name,age,job},初始化Person对象数组，有3个person对象，并按照age从大到小进行排序
    // 写出四种访问修饰符和各自的访问权限
    // private 本类
    // 默认 本类 同包
    // protect 本类 同包 子类
    // public 本类 子类 同包 外部。


    public static void main(String[] args) {

        List<Person> list = new ArrayList<>();

        Person person1 = Person.builder()
                .age(11)
                .name("111")
                .job("222")
                .build();

        Person person2 = Person.builder()
                .age(12)
                .name("112")
                .job("223")
                .build();

        Person person3 = Person.builder()
                .age(2)
                .name("121")
                .job("212")
                .build();

        list = List.of(person1, person2, person3);

        List<Person> collect = list.stream()
                .sorted((o1, o2) -> o1.getAge() - o2.getAge())
                .collect(Collectors.toList());

        collect.forEach(System.out::println);


    }
}

@Data
@Builder
class Person{
    private String name;
    private Integer age;
    private String job;
}
