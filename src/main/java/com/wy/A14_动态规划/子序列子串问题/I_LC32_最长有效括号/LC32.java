package com.wy.A14_动态规划.子序列子串问题.I_LC32_最长有效括号;

//复杂度n
class Solution {
    public int longestValidParentheses(String s) {
        int ret = 0;
        char[] sArray = s.toCharArray();
        int[] dp = new int[sArray.length];
        dp[0] = 0;
        for (int j = 1; j < sArray.length; j++) {
            if (sArray[j] == ')') {
                if (sArray[j - 1] == '(')
                    dp[j] = (j >= 2 ? dp[j - 2] : 0) + 2;
                else if (j - dp[j - 1] - 1 >= 0 && sArray[j - dp[j - 1] - 1] == '(')
                    dp[j] = dp[j - 1] + 2 + (j - dp[j - 1] - 2 >= 0 ? dp[j - dp[j - 1] - 2] : 0);
                else
                    dp[j] = 0;
                ret = Math.max(ret, dp[j]);
            }
        }
        return ret;
    }
}

public class LC32 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "(())()())(";
        System.out.println(solution.longestValidParentheses(s));
    }
}
