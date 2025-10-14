package com.kira.java.day04;

/**
 * @author Kira
 * @create 2025-08-15 14:27
 */
class A { //父类
    public int i = 10;

    public int sum() {
// 调用的是运行类型 (B) 的 getI() 方法, 但 getI() 在 B 中返回的是 B 的 i (20)
// 因此这里是 return this.getI() + 10; -> B.getI() 返回 20 -> 20 + 10 = 30
// **** 注意：之前的英文注释在此处对结果的推断有误，sum() 会调用被 B 重写的 getI() ****
// 修正：根据动态绑定，`getI()` 会调用 B 类的方法
        return getI() + 10; // 调用 B 的 getI() -> 返回 B 的 i (20) -> 20 + 10 = 30
    }

    public int sum1() {
// 属性没有动态绑定，看编译时类型 A -> 使用 A 的 i
        return i + 10; // 使用 A 的 i -> 10 + 10 = 20
    }

    public int getI() {
// 属性没有动态绑定，看编译时类型 A -> 使用 A 的 i
        return i;// 使用 A 的 i -> 返回 10
    }
}

class B extends A { //子类
    public int i = 20;// 隐藏了 A 类的 i

    @Override
    public int sum() {
// 使用 B 的 i -> 20 + 20 = 40
        return i + 20;
    }

    @Override // 显式标记重写 (可选，但推荐)
    public int getI() {// 重写了 A 的 getI()
// 使用 B 的 i -> 返回 20
        return i;
    }

    // 注意：B 类没有显式写 sum1() 方法，因此继承 A 类的 sum1()
// 这意味着当通过 B 类型引用调用 sum1 时，执行的是 A 类定义的 sum1 逻辑，但访问的 i 是 B 类的 i (因为 A.sum1 内部访问的是 this.i)
// **** 再次审视图片，图片中 Class B *确实* 定义了 sum1() ****
    @Override // 显式标记重写 (可选，但推荐)
    public int sum1() {// 重写了 A 的 sum1() - 根据图片内容添加
        // 使用 B 的 i -> 20 + 10 = 30
        return i + 10;
    }
}

public class OOP02 {
    public static void main(String[] args) {
        //main 方法中
        A a = new B(); //向上转型 (编译时类型: A, 运行时类型: B)

// 方法调用：应用动态绑定。实际对象是B，所以如果方法被重写，则调用B的方法。
        System.out.println(a.sum());// 调用 B 重写的 sum() -> 执行 B.sum() 逻辑 -> B.i(20) + 20 = 40。 输出: 40
// System.out.println(a.sum1()); // 调用 B 重写的 sum1() -> 执行 B.sum1() 逻辑 -> B.i(20) + 10 = 30。 输出: 30

// 对比属性访问（无动态绑定）：
        System.out.println(a.i); // 字段访问：无动态绑定。使用编译时类型 A 的 i。 输出: 10

    }
}