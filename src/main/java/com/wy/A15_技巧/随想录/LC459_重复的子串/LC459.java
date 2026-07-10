package com.wy.A15_技巧.随想录.LC459_重复的子串;

//复杂度n
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        int[] next = getNext(s.toCharArray());
        return next[n - 1] > 0 && n % (n - next[n - 1]) == 0;
    }
    private int[] getNext(char[] s1) {
        int[] next = new int[s1.length];
        int j = 0;
        for (int i = 1; i < s1.length; i++) {
            while (j > 0 && s1[i] != s1[j]) {
                j = next[j - 1];
            }
            if (s1[i] == s1[j]) {
                next[i] = j + 1;
                j++;
            } else {
                next[i] = 0;
            }
        }
        return next;
    }
}

public class LC459 {
    public static void main(String[] args) {

    }
}
