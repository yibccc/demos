package com.kira.java.day10;

import java.util.concurrent.atomic.AtomicStampedReference;

/**
 * @author Kira
 * @create 2025-09-03 20:55
 */
public class ABADemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicStampedReference<String> ref =
                new AtomicStampedReference<>("A", 1);

        // 模拟ABA问题场景
        Thread thread1 = new Thread(() -> {
            int stamp = ref.getStamp();
            String value = ref.getReference();
            System.out.println("Thread1读取: value=" + value + ", stamp=" + stamp);

            try {
                Thread.sleep(1000); // 模拟处理时间
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // 尝试从A更新到C，期望版本戳为1
            boolean success = ref.compareAndSet("A", "C", 1, stamp + 1);
            System.out.println("Thread1更新结果: " + success);
        });

        Thread thread2 = new Thread(() -> {
            try {
                Thread.sleep(500);

                // A -> B (版本戳 1 -> 2)
                ref.compareAndSet("A", "B", 1, 2);
                System.out.println("Thread2: A -> B");

                // B -> A (版本戳 2 -> 3) - 这就是ABA中的最后一个A
                ref.compareAndSet("B", "A", 2, 3);
                System.out.println("Thread2: B -> A");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("最终: value=" + ref.getReference() +
                ", stamp=" + ref.getStamp());
    }
}

