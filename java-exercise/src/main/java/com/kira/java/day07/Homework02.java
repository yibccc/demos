package com.kira.java.day07;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author Kira
 * @create 2025-08-29 19:30
 */
public class Homework02 {

    //4.通过继承实现员工工资核算打印功能
    //父类：员工类
    //子类：部门经理类、普通员工类
    //(1)部门经理工资=1000+单日工资*天数*等级(1.2)
    //(2)普通员工工资=单日工资*天数*等级(1.0)
    //(3)员工属性：姓名，单日工资，工作天数
    //(4)员工方法（打印工资）
    //(5)普遍员工及部门经理都是员工子类，需要重写打印工资方法。
    //(5)定义并初始化普通员工对像，调用打印工资方法输入工资，定义并初始化部门经理对象，
    //调用打印工资方法输入工资

    public static void main(String[] args) {

        BaseEmployee zhangsan = new Ptong("zhangsan", 1000, 10);
        System.out.println(zhangsan.printSalary());
    }
}

@Data
abstract class BaseEmployee{
    private String name;
    private Integer salary;
    private Integer number;

    public BaseEmployee() {
    }

    public BaseEmployee(String name, Integer salary, Integer number) {
        this.name = name;
        this.salary = salary;
        this.number = number;
    }

    public abstract Double printSalary();

}

@Data
@EqualsAndHashCode(callSuper = false)
class Ptong extends BaseEmployee{


    public Ptong(String name, Integer salary, Integer number) {
        super(name, salary, number);
    }

    public Ptong() {
    }

    @Override
    public Double printSalary() {
        return getSalary()*getNumber()*1.0;
    }
}
