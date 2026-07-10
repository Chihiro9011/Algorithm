package com.wy.A14_动态规划.子序列子串问题.J_LC583_两个字符串的删除操作;

//复杂度mn
class Solution {
    public int minDistance(String word1, String word2) {
        char[] w1 = word1.toCharArray(), w2 = word2.toCharArray();
        int[][] dp = new int[w1.length + 1][w2.length + 1];
        for (int i = 1; i <= w1.length; i++) {
            dp[i][0] = i;
        }
        for (int j = 1; j <= w2.length; j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= w1.length; i++) {
            for (int j = 1; j <= w2.length; j++) {
                if (w1[i - 1] == w2[j - 1])
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + 1;
            }
        }
        return dp[w1.length][w2.length];
    }
}

public class LC583 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String word1 = "eat", word2 = "sea";
        System.out.println(solution.minDistance(word1, word2));
    }
}
