package com.kira.java.day15;

import lombok.extern.slf4j.Slf4j;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Kira
 * @create 2025-10-07 13:56
 * @description: 练习正则表达式
 */
@Slf4j
public class Regex {
    public static void main(String[] args) {
        String context = "This is a sample string for RegEx practice. " +
                "It contains several numbers like 12345, 987.65, " +
                "and negative -100. There are various punctuation marks:" +
                " periods., commas,, question? exclamation! " +
                "and semicolons;. We also have different words with mixed cases:" +
                " JavaScript, python, PHP, Ruby, Java, C#, GoLang. " +
                "Email addresses: user@example.com, admin_user@sub.domain.org, " +
                "test.123@mail.co.uk. " +
                "IP Addresses: 192.168.1.1, 10.0.0.255, 172.16.0.10. " +
                "Dates in various formats: 2023-11-28, 11/28/2023, 28-Nov-2023. " +
                "Some special characters: #$%^&*()_+-=[]{}\\|;:'\"<>,./? " +
                "Even some hexadecimal values: 0xDEADBEEF, 0xffaacc, 0X01. " +
                "Words with repeated letters: balloon, Mississippi, bookkeeper." +
                " A final sentence to conclude: Thank you for your practice! " +
                "This string is 42 units long.";

        // 目标：匹配四个数字 "\\d" 表示一个任意数字
        String regStr = "\\d{4}(\\w)?";
        // 分组：一个（）就是一组
        String regStr01 = "(\\d\\d)(\\d\\d)";

        String regStr02 = "e..n";
        // 创建模式对象
        Pattern pattern = Pattern.compile(regStr02,Pattern.CASE_INSENSITIVE);
        // 创建匹配器
        Matcher matcher = pattern.matcher(context);

        // 匹配
        while (matcher.find()) {
            log.info("找到：{}",matcher.group(0));
        }

    }
}
