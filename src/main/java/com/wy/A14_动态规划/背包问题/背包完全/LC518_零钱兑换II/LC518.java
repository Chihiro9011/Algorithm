package com.wy.A14_动态规划.背包问题.背包完全.LC518_零钱兑换II;

//装满背包，求物品的组合数
//复杂度nm
class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        for (int j = 0; j <= amount; j++) {
            if (j % coins[0] == 0) dp[j] = 1;
        }
        for (int i = 1; i < coins.length; i++) {
            for (int j = coins[i]; j <= amount; j++) {
                dp[j] = dp[j] + dp[j - coins[i]];
            }
        }
        return dp[amount];
    }
}

public class LC518 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] coins = {1, 2, 5};
        int amount = 5;
        System.out.println(solution.change(amount, coins));
    }
}
