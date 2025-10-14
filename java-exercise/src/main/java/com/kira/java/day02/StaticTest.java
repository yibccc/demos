package com.kira.java.day02;

/**
 * @author Kira
 * @create 2025-08-13 14:07
 */
public class StaticTest {

    // 静态泛型方法 - 不需要创建对象
    public static <T> void staticMethod(T item) {
        System.out.println("静态方法处理: " + item.getClass());
    }

    public static void main(String[] args) {

        // 静态
//        StaticTest.<int>staticMethod(1);// 不能使用基本类型
        StaticTest.<Integer>staticMethod(new Integer(1));

        InstanceTest<Integer> instanceTest = new InstanceTest<>();
        instanceTest.setData(5);

        // 编译器自动推断类型
        instanceTest.processData(new Float(7f));
        instanceTest.processData(new Double(9d));

        // 显式指定类型参数
        instanceTest.<Long>processData(new Long(11L));
    }
}

class InstanceTest<T>{

    private T data;

    // 实例泛型方法 - 使用类的泛型参数
    public void setData(T data) {
        this.data = data;
    }

    // 实例泛型方法 - 定义新的泛型参数
    public <U> void processData(U processor) {
        System.out.println("处理数据: " + data + " 使用处理器: " + processor.getClass());
    }
}
