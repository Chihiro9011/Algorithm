package com.wy.A14_动态规划.子序列子串问题.M_LC392_判断子序列;

//复杂度mn
class Solution {
    public boolean isSubsequence(String s, String t) {
        char[] s1 = s.toCharArray(), t1 = t.toCharArray();
        int[][] dp = new int[s1.length + 1][t1.length + 1];
        //initial
        for (int i = 1; i <= s1.length; i++) {
            for (int j = 1; j <= t1.length; j++) {
                if (s1[i - 1] == t1[j - 1])
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = dp[i][j - 1];
            }
        }
        return dp[s1.length][t1.length] == s1.length;
    }
}

public class LC392 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abc", t = "ahbgdc";
        System.out.println(solution.isSubsequence(s, t));
    }
}
