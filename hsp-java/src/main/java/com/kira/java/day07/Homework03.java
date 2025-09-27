package com.kira.java.day07;

import lombok.Data;

/**
 * @author Kira
 * @create 2025-08-29 19:32
 */
public class Homework03 {

    // 5.设计父类一员工类。子类：工人类，农民类，教师类，科学家类，服务生类。
    //(1)其中工人，农民，服务生只有基本工资
    //(2)教师除基本工资外，还有课酬（元/天）
    //(3)科学家除基本工资外，还有年终奖
    //(4)编写一个测试类，将各种类型的员工的全年工资打印出来

    public static void main(String[] args) {

        BaseEmployee ptongE = new PtongE("zhangsan", 1000, 10);
        BaseEmployee zhangsan = new Scientist("zhangsan", 1000, 10, 1000.0);

        System.out.println(ptongE.printSalary());
        System.out.println(zhangsan.printSalary());
    }
}

@Data
abstract class BaseEmpolyee{
    private Double salary;

    public BaseEmpolyee() {
    }

    public BaseEmpolyee(Double salary) {
        this.salary = salary;
    }

    public abstract void printSalary();
}

@Data
class Scientist extends BaseEmployee{

    private Double bonus;

    public Scientist() {
    }

    public Scientist(String name, Integer salary, Integer number, Double bonus) {
        super(name, salary, number);
        this.bonus = bonus;
    }

    @Override
    public Double printSalary() {
        return getSalary()+ bonus;
    }
}

@Data
class PtongE extends BaseEmployee{
    public PtongE() {
    }

    public PtongE(String name, Integer salary, Integer number) {
        super(name, salary, number);
    }

    @Override
    public Double printSalary() {
        return getSalary().doubleValue();
    }
}