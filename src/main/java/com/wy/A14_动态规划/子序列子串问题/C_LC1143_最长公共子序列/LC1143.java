package com.wy.A14_动态规划.子序列子串问题.C_LC1143_最长公共子序列;

//复杂度mn
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        char[] s1 = text1.toCharArray(), s2 = text2.toCharArray();
        int[][] dp = new int[s1.length + 1][s2.length + 1];
        //initial
        for (int i = 1; i <= s1.length; i++) {
            for (int j = 1; j <= s2.length; j++) {
                if (s1[i - 1] == s2[j - 1])
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp[s1.length][s2.length];
    }
}

public class LC1143 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s1 = "abcde";
        String s2 = "ace";
        System.out.println(solution.longestCommonSubsequence(s1, s2));
    }
}
