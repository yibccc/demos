package com.kira.java.day07;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author Kira
 * @create 2025-08-29 19:28
 */
public class Homework01 {

//    (1)要求有属性“姓名name”,“年龄age”,“职称post”,“基本工资salary'
//    (2)编写业务方法，introduce(),实现输出一个教师的信息。
//    (3)编写教师类的三个子类：教授类、副教授类、讲师类。工资级别分别为：教授为1.3、副教授为1.2、讲师类1.1。
//    在三个子类里面都重写父类的introduce()方法。
//    (4)定义并初始化一个老师对象，调用业务方法，实现对象基本信息的后台打印.

    public static void main(String[] args) {

        Teacher teacher = new Teacher("zhangsan", 17, "教授", BigDecimal.valueOf(10000));
        teacher.introduce();

        Teacher professor = new Professor("zhangsan", 17, "教授", BigDecimal.valueOf(10000));

        professor.introduce();
    }
}


@AllArgsConstructor
@NoArgsConstructor
class Teacher{
    private String name;
    private Integer age;
    private String post;
    private BigDecimal salary;

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", post='" + post + '\'' +
                ", salary=" + salary +
                '}';
    }

    public void introduce(){
        System.out.println(toString());
    }
}

@EqualsAndHashCode(callSuper = true)
class Professor extends Teacher{

    public Professor(String name, Integer age, String post, BigDecimal salary) {
        super(name, age, post, salary.multiply(BigDecimal.valueOf(1.1)));
    }

    public Professor() {
    }

    @Override
    public void introduce() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return super.toString();
    }
}