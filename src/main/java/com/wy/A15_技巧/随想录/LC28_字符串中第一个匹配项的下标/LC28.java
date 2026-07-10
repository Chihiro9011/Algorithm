package com.wy.A15_技巧.随想录.LC28_字符串中第一个匹配项的下标;

//复杂度m+n
class Solution {
    public int strStr(String s, String pattern) {
        char[] s1 = s.toCharArray(), p1 = pattern.toCharArray();
        int[] next = getNext(p1);
        int j = 0;
        for (int i = 0; i < s1.length; i++) {
            while (j > 0 && s1[i] != p1[j]) {
                j = next[j - 1];
            }
            if (s1[i] == p1[j]) {
                j++;
                if (j == p1.length) return i - p1.length + 1;
            }
        }
        return -1;
    }
    private int[] getNext(char[] p1) {
        int[] next = new int[p1.length];
        int j = 0;
        for (int i = 1; i < p1.length; i++) {
            while (j > 0 && p1[i] != p1[j]) {
                j = next[j - 1];
            }
            if (p1[i] == p1[j]) {
                next[i] = j + 1;
                j++;
            } else {
                next[i] = 0;
            }
        }
        return next;
    }
}

public class LC28 {
    public static void main(String[] args) {

    }
}
