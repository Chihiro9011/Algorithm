package com.wy.A14_动态规划.子序列子串问题.H_LC05_最长回文子串;

//复杂度n2
class Solution {
    public String longestPalindrome(String s) {
        int left = 0, right = 0;
        char[] s1 = s.toCharArray();
        boolean[][] dp = new boolean[s1.length][s1.length];
        for (int i = s1.length - 1; i >= 0; i--) {
            for (int j = i; j < s1.length; j++) {
                if (s1[i] != s1[j])
                    dp[i][j] = false;
                else if (j == i || j == i + 1)
                    dp[i][j] = true;
                else
                    dp[i][j] = dp[i + 1][j - 1];
                if (dp[i][j] && j - i > right - left) {
                    right = j;
                    left = i;
                }
            }
        }
        return s.substring(left, right + 1);
    }
}

public class LC05 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "babad";
        System.out.println(solution.longestPalindrome(s));
    }
}
