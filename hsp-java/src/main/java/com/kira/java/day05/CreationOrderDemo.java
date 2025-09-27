package com.kira.java.day05;

/**
 * @author Kira
 * @create 2025-08-16 13:58
 */
public class CreationOrderDemo {
    // ① 静态部分：先调用静态变量和静态代码块，按定义顺序
    static int staticVar1 = 10;// 静态变量1
    static {
        System.out.println("1. 静态代码块1 执行了！ (staticVar1 已初始化为 " + staticVar1 + ")");
    }

    static int staticVar2 = 20;// 静态变量2
    static {
        System.out.println("2. 静态代码块2 执行了！ (staticVar2 已初始化为 " + staticVar2 + ")");
    }

    // ② 普通部分：创建对象时调用普通代码块和普通变量，按定义顺序
    {
        System.out.println("3. 普通代码块1 执行了！");
    }

    int instanceVar1 = 30;// 普通变量1

    {
        System.out.println("4. 普通代码块2 执行了！ (instanceVar1 已初始化为 " + instanceVar1 + ")");
    }

    int instanceVar2 = 40;// 普通变量2

    // ③ 构造方法：最后调用
    public CreationOrderDemo() {
        System.out.println("5. 构造方法 执行了！ (对象已完全初始化，instanceVar2 是 " + instanceVar2 + ")");
    }

    public static void main(String[] args) {
        System.out.println("主方法启动：准备创建对象...");
        new CreationOrderDemo();// 创建一个对象，观察顺序
        System.out.println("---");
        System.out.println("再创建第二个对象，看看顺序是否重复！");
        new CreationOrderDemo();// 创建第二个对象，展示普通和构造部分会重复
    }
}
