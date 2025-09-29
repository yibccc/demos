package com.kira.aop.exercise;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Kira
 * @create 2025-09-27 22:23
 * @description:
 */
@SpringBootTest
public class SmartAnimalTest {

    @Autowired
    private SmartAnimalable smartDog;

    @Test
    public void testAop() {
        float sum = smartDog.getSum(1f, 1f);
        System.out.println(sum + "" + smartDog.getClass());
    }

    @Test
    public void testAop2() {
        float sub = smartDog.getSub(1f, 2f);
        System.out.println(sub);
    }
}
