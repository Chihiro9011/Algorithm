package com.wy.A14_动态规划.子序列子串问题.G_LC516_最长回文子序列;

//复杂度n2
class Solution {
    public int longestPalindromeSubseq(String s) {
        char[] sArray = s.toCharArray();
        int[][] dp = new int[sArray.length][sArray.length];
        for (int i = 0; i < sArray.length; i++) {
            dp[i][i] = 1;
        }
        for (int i = sArray.length - 1; i >= 0; i--) {
            for (int j = i + 1; j < sArray.length; j++) {
                if (sArray[i] == sArray[j])
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                else
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
            }
        }
        return dp[0][sArray.length - 1];
    }
}

public class LC516 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "bbbab";
        System.out.println(solution.longestPalindromeSubseq(s));
    }
}
