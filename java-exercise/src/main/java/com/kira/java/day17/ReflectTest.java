package com.kira.java.day17;

import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Properties;

/**
 * @author Kira
 * @create 2025-10-11 13:24
 * @description:
 */
public class ReflectTest {
    public static void main(String[] args) throws Exception {
        Properties properties = new Properties();
        properties.load(new FileInputStream("java-exercise\\src\\re.properties"));
        String classfullpath = properties.getProperty("classfullpath");
        Class<?> aClass = Class.forName(classfullpath);
//        Object o = aClass.getDeclaredConstructor().newInstance();
//        System.out.println(o.getClass());
//
//        Method method = aClass.getMethod("eat");
//        method.invoke(o);
//
//        Field id = aClass.getField("id");
//        System.out.println(id.get(o));
//
//        Constructor<?> constructor = aClass.getConstructor();
//        System.out.println(constructor);
//
//        Constructor<?> constructor1 = aClass.getConstructor(Long.class);
//        System.out.println(constructor1);

        // 爆破构造器
        Constructor<?> declaredConstructor = aClass.getDeclaredConstructor(String.class, Long.class, String.class);
        declaredConstructor.setAccessible(true);
        Object o1 = declaredConstructor.newInstance("张三", 123456L, "唱歌");
        System.out.println(o1);
        System.out.println("---------");
        // 爆破方法
        Constructor<?> declaredConstructor02 = aClass.getDeclaredConstructor();
        Object o = declaredConstructor02.newInstance();
        Field getHobby = aClass.getDeclaredField("hobby");
        getHobby.setAccessible(true);
        getHobby.set(o,"xizao");
        System.out.println(o);
        System.out.println("---------");
        // 爆破属性
        Object o2 = declaredConstructor02.newInstance();
        Field getHobby2 = aClass.getDeclaredField("hobby");
        Method getHobbySaying = aClass.getDeclaredMethod("getHobbySaying");
        getHobby2.setAccessible(true);
        getHobby2.set(o2,"xizao");
        getHobbySaying.setAccessible(true);
        getHobbySaying.invoke(o2);
    }
}
