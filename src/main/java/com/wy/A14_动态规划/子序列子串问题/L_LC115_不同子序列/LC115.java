package com.wy.A14_动态规划.子序列子串问题.L_LC115_不同子序列;

//复杂度mn
class Solution {
    public int numDistinct(String s, String t) {
        char[] s1 = s.toCharArray(), t1 = t.toCharArray();
        int[][] dp = new int[s1.length + 1][t1.length + 1];
        for (int j = 0; j <= s1.length; j++) {
            dp[0][j] = 1;
        }
        for (int i = 1; i <= s1.length; i++) {
            for (int j = 1; j <= t1.length; j++) {
                if (s1[i - 1] == t1[j - 1])
                    dp[i][j] = dp[i - 1][j - 1] + dp[i][j - 1];
                else
                    dp[i][j] = dp[i][j - 1];
            }
        }
        return dp[s1.length][t1.length];
    }
}

public class LC115 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "rabbit", t = "rabbbit";
        System.out.println(solution.numDistinct(s, t));
    }
}
