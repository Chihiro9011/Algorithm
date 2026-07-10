package com.wy.A14_动态规划.股票问题.LC714_买卖多次and手续费;

//复杂度n
class Solution {
    public int maxProfit(int[] prices, int fee) {
        int[][] dp = new int[prices.length][2];
        dp[0][0] = -prices[0];
        dp[0][1] = 0;
        for (int i = 1; i < prices.length; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] - prices[i]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] + prices[i] - fee);
        }
        return dp[prices.length - 1][1];
    }
}

public class LC714 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] prices = {1, 3, 2, 8, 4, 9};
        int fee = 2;
        System.out.println(solution.maxProfit(prices, fee));
    }
}
