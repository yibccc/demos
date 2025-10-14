package com.kira.java.day17;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Kira
 * @create 2025-10-11 13:28
 * @description:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private String username;
    public Long id = 11111111L;
    private String hobby;

    public void eat(){
        System.out.println("吃东西");
    }

    public Person(Long id) {
        this.id = id;
    }

    private void getHobbySaying(){
        System.out.println("我喜欢"+hobby);
    }
}
