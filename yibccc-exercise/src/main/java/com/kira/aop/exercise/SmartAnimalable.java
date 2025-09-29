package com.kira.aop.exercise;

import org.springframework.stereotype.Component;

/**
 * @author Kira
 * @create 2025-09-27 22:00
 * @description:
 */
@Component
public interface SmartAnimalable {
    float getSum(float i, float j);
    float getSub(float i, float j);
}
