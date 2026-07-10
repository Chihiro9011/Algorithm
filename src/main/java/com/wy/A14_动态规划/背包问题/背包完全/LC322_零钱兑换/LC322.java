package com.wy.A14_动态规划.背包问题.背包完全.LC322_零钱兑换;

import java.util.Arrays;

//装满背包，求物品的最少数量
//复杂度nm，m=amount
class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, 0x3f3f3f3f);
        for (int j = 0; j <= amount; j++) {
            if (j % coins[0] == 0) dp[j] = j / coins[0];
        }
        for (int i = 1; i < coins.length; i++) {
            for (int j = coins[i]; j <= amount; j++) {
                dp[j] = Math.min(dp[j], dp[j - coins[i]] + 1);
            }
        }
        return dp[amount] == 0x3f3f3f3f ? -1 : dp[amount];
    }
}

public class LC322 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] coins = {2};
        int amount = 3;
        System.out.println(solution.coinChange(coins, amount));
    }
}
