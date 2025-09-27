package com.kira.java.day08;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Objects;

/**
 * @author Kira
 * @create 2025-08-30 14:44
 */
public class Homework05 {

    // 9.设计一个Point类，其x和y坐标可以通过构造器提供。提供一个子类LabeledPoint,其
    //构造器接受一个标签值和x,y坐标，比如：new LabeledPoint(“Black
    //Thursday”,1929,230.07),写出对应的构造器即可Homework09.java

    //10.编写Doctor类{name,age,job,gender,sal)
    //相应的getter0和setter0方法，5个参数的造器，重写父类的equals0方法：public
    //boolean equals(Object obj),并判断测试类中创建的两个对象是否相等。相等就是判断
    //属性是否相同

    public static void main(String[] args) {
        Doctor zs = new Doctor("张三", 18, 5000D);
        Doctor doctor = new Doctor("张三", 18, 5000D);
        System.out.println(Objects.equals(zs,doctor));
    }

}

@Data
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
class Doctor{
    private String name;
    private Integer age;
    private Double salary;


}
class Point{
    private Integer x;
    private Double y;

    public Point(Integer x, Double y) {
        this.x = x;
        this.y = y;
    }

    public Point() {
    }
}

class LabeledPoint extends Point{
    private String tag;

    public LabeledPoint(String tag, Integer x, Double y) {
        super(x, y);
        this.tag = tag;
    }

    public LabeledPoint() {
    }
}