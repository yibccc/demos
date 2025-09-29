package com.kira.aop.exercise;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author Kira
 * @create 2025-09-27 22:04
 * @description:
 */
@Component
@Aspect
public class SmartAnimalAspect {

    @Before("execution(public float com.kira.aop.exercise.SmartAnimalable.getSum(float,float))")
    public void showBeginLog(JoinPoint joinPoint){
        System.out.println("前置通知");
        Signature signature = joinPoint.getSignature();
        System.out.println("方法名："+signature.getName()+"参数："+ Arrays.asList(joinPoint.getArgs()));
    }

    @After("execution(public float com.kira.aop.exercise.SmartAnimalable.getSub(float ,float ))")
    public void showAfterLog(JoinPoint joinPoint){
        System.out.println("后置通知");
        Signature signature = joinPoint.getSignature();
        System.out.println("方法名："+signature.getName()+"参数："+ Arrays.asList(joinPoint.getArgs()));
    }
}
