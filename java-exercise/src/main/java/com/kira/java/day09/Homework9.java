package com.kira.java.day09;

import lombok.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @author Kira
 * @create 2025-09-01 19:24
 */
public class Homework9 {

    public static void main(String[] args) {

        Person student = new Student("zs", "男", 19, 1001L);
        student.printInfo();
        Person teacher = new Teacher("ls", "女", 18, 10);
        teacher.printInfo();
        List<Person> people = new ArrayList<>();
        people.add(student);
        people.add(teacher);
        people.stream()
                .sorted((o1, o2) -> o1.getAge() -o2.getAge())
                .forEach(person -> System.out.println(person.getName()));
    }
}

@Data
@AllArgsConstructor
@NoArgsConstructor
abstract class Person{
    private String name;
    private String sex;
    private Integer age;


    public abstract void play();

    public abstract void printInfo();
}

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
class Student extends Person{
    private Long stuId;

    public Student(String name, String sex, Integer age, Long stuId) {
        super(name, sex, age);
        this.stuId = stuId;
    }

    @Override
    public void play() {
        System.out.println(this.getName() + "爱玩足球");
    }

    @Override
    public void printInfo() {
        System.out.println("学生的信息：\n姓名："+getName()+"\n"+"年龄："+getAge()+"\n"+"性别："+getSex()+"\n"+"学号："+getStuId());
        study();
        play();
    }

    public void study(){
        System.out.println("我承诺我会好好学习");
    }
}

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
class Teacher extends Person{
    private Integer workAge;

    public Teacher(String name, String sex, Integer age, Integer workAge) {
        super(name, sex, age);
        this.workAge = workAge;
    }

    @Override
    public void printInfo() {
        System.out.println("老师的信息：\n姓名："+getName()+"\n"+"年龄："+getAge()+"\n"+"性别："+getSex()+"\n"+"工龄："+getWorkAge());
        teach();
        play();
    }
    public void teach(){
        System.out.println("我承诺我会认真教学");
    }

    @Override
    public void play() {
        System.out.println(this.getName() + "爱下象棋");
    }
}
