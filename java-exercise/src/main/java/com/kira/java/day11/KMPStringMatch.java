package com.kira.java.day11;

/**
 * 完整的KMP算法实现
 */
public class KMPStringMatch {
  
    /**
     * 构建前缀表
     */
    private static int[] buildPrefixTable(String pattern) {
        int m = pattern.length();
        int[] prefixTable = new int[m];
        prefixTable[0] = 0;
      
        int len = 0;
        int i = 1;
      
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                prefixTable[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = prefixTable[len - 1];
                } else {
                    prefixTable[i] = 0;
                    i++;
                }
            }
        }
      
        return prefixTable;
    }
  
    /**
     * KMP字符串匹配算法
     * @param text 文本串
     * @param pattern 模式串
     * @return 找到的第一个匹配位置，未找到返回-1
     */
    public static int kmpSearch(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
      
        int n = text.length();
        int m = pattern.length();
      
        // 构建前缀表
        int[] prefixTable = buildPrefixTable(pattern);
      
        int i = 0; // 文本串指针
        int j = 0; // 模式串指针
      
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                // 字符匹配，两个指针都前进
                i++;
                j++;
            }
          
            if (j == m) {
                // 找到完整匹配
                return i - j;
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                // 失配处理
                if (j != 0) {
                    // 利用前缀表跳过已匹配的部分
                    j = prefixTable[j - 1];
                } else {
                    // j为0时，只能移动文本串指针
                    i++;
                }
            }
        }
      
        return -1; // 未找到
    }
  
    /**
     * 查找所有匹配位置
     */
    public static java.util.List<Integer> kmpSearchAll(String text, String pattern) {
        java.util.List<Integer> positions = new java.util.ArrayList<>();
        if (pattern.isEmpty()) return positions;
      
        int n = text.length();
        int m = pattern.length();
        int[] prefixTable = buildPrefixTable(pattern);
      
        int i = 0; // 文本串指针
        int j = 0; // 模式串指针
      
        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }
          
            if (j == m) {
                // 找到一个匹配
                positions.add(i - j);
                // 继续查找下一个匹配
                j = prefixTable[j - 1];
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = prefixTable[j - 1];
                } else {
                    i++;
                }
            }
        }
      
        return positions;
    }
  
    /**
     * 演示KMP算法的执行过程
     */
    public static void demonstrateKMP(String text, String pattern) {
        System.out.println("=== KMP算法演示 ===");
        System.out.println("文本串: " + text);
        System.out.println("模式串: " + pattern);
      
        // 显示前缀表
        int[] prefixTable = buildPrefixTable(pattern);
        System.out.print("前缀表: [");
        for (int i = 0; i < prefixTable.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(prefixTable[i]);
        }
        System.out.println("]");
      
        // 查找匹配
        int position = kmpSearch(text, pattern);
        if (position != -1) {
            System.out.println("找到匹配位置: " + position);
            System.out.println("匹配结果验证: " + text.substring(position, position + pattern.length()));
        } else {
            System.out.println("未找到匹配");
        }
      
        // 查找所有匹配
        java.util.List<Integer> allPositions = kmpSearchAll(text, pattern);
        System.out.println("所有匹配位置: " + allPositions);
    }
  
    public static void main(String[] args) {
        // 测试用例1
        demonstrateKMP("abcabcabcacab", "abcac");
      
        System.out.println();
      
        // 测试用例2
        demonstrateKMP("aabaacaabaa", "aaba");
      
        System.out.println();
      
        // 测试用例3：重复模式
        demonstrateKMP("abababcababa", "ababa");
    }
}