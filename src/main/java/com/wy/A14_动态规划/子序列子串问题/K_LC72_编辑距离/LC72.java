package com.wy.A14_动态规划.子序列子串问题.K_LC72_编辑距离;

//复杂度mn
class Solution {
    public int minDistance(String s, String t) {
        char[] s1 = s.toCharArray(), t1 = t.toCharArray();
        int[][] dp = new int[s1.length + 1][t1.length + 1];
        for (int j = 1; j <= t1.length; j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= s1.length; i++) {
            dp[i][0] = i;
        }
        for (int i = 1; i <= s1.length; i++) {
            for (int j = 1; j <= t1.length; j++) {
                if (s1[i - 1] == t1[j - 1])
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = Math.min(dp[i][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j - 1])) + 1;
            }
        }
        return dp[s1.length][t1.length];
    }
}

public class LC72 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String word1 = "horse", word2 = "ros";
        System.out.println(solution.minDistance(word1, word2));
    }
}
