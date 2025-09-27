package com.kira.java.day11;

/**
 * @author Kira
 * @create 2025-09-04 13:25
 */
public class KMP {
    public static void main(String[] args) {

        KMPDemo.buildPrefixTable("abcabcd");
        KMPDemo.demonstratePrefixTable();
    }
}

/**
 * KMP算法核心：构建前缀表（部分匹配表）
 */
class KMPDemo {

    /**
     * 构建前缀表（部分匹配表）
     * 前缀表[i] = 模式串中前i+1个字符的最长公共前后缀的长度
     */
    public static int[] buildPrefixTable(String pattern) {
        int m = pattern.length();
        int[] prefixTable = new int[m];

        // prefixTable[0] 总是0，因为单个字符没有真前缀和后缀
        prefixTable[0] = 0;

        // len表示当前最长公共前后缀的长度
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                // 找到匹配，长度加1
                len++;
                prefixTable[i] = len;
                i++;
            } else {
                if (len != 0) {
                    // 失配，但len不为0，回退到前一个可能的位置
                    len = prefixTable[len - 1];
                    // 注意：这里i不增加，要重新比较当前字符
                } else {
                    // len为0，说明没有公共前后缀
                    prefixTable[i] = 0;
                    i++;
                }
            }
        }

        return prefixTable;
    }

    /**
     * 演示前缀表的构建过程
     */
    public static void demonstratePrefixTable() {
        String pattern = "abcabca";
        System.out.println("模式串: " + pattern);
        for (char c : pattern.toCharArray()) {
            System.out.printf("%4c", c);
        }
        System.out.println();

        System.out.print("索引: ");
        for (int i = 0; i < pattern.length(); i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        int[] prefixTable = buildPrefixTable(pattern);
        System.out.print("前缀表:");
        for (int val : prefixTable) {
            System.out.printf("%4d", val);
        }
        System.out.println();

        // 详细解释每个位置的含义
        System.out.println("\n详细解释：");
        for (int i = 0; i < pattern.length(); i++) {
            String substring = pattern.substring(0, i + 1);
            System.out.println("子串 \"" + substring + "\" 的最长公共前后缀长度: " + prefixTable[i]);

            if (prefixTable[i] > 0) {
                String prefix = substring.substring(0, prefixTable[i]);
                String suffix = substring.substring(substring.length() - prefixTable[i]);
                System.out.println("  -> 公共部分: \"" + prefix + "\" (前缀) = \"" + suffix + "\" (后缀)");
            }
        }
    }
}

