package com.wy.A14_动态规划.股票问题.LC188_买卖K次;

//复杂度nk
class Solution {
    public int maxProfit(int k, int[] prices) {
        int[][] dp = new int[prices.length][2 * k];
        for (int j = 0; j < 2 * k; j++) {
            if (j % 2 == 0)
                dp[0][j] = -prices[0];
        }
        for (int i = 1; i < prices.length; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], -prices[i]);
            for (int j = 1; j < 2 * k; j++) {
                if (j % 2 == 0)
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - 1] - prices[i]);
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - 1] + prices[i]);
            }
        }
        return dp[prices.length - 1][2 * k - 1];
    }
}

public class LC188 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] prices = {3, 2, 6, 5, 0, 3};
        int k = 2;
        System.out.println(solution.maxProfit(k, prices));
    }
}
