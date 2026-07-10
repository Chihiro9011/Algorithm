package com.wy.A14_动态规划.背包问题.背包01.LC1049_最后一块石头的重量;

//固定背包容量，最多能装多少
//复杂度nm，m是sum / 2
class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        for (int num : stones) {
            sum += num;
        }
        int bagSize = sum / 2;
        int[] dp = new int[bagSize + 1];
        for (int j = 0; j <= bagSize; j++) {
            dp[j] = j >= stones[0] ? stones[0] : 0;
        }
        for (int i = 1; i < stones.length; i++) {
            for (int j = bagSize; j >= stones[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - stones[i]] + stones[i]);
            }
        }
        return sum - dp[bagSize] - dp[bagSize];
    }
}

public class LC1049 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] stones = {2, 7, 4, 1, 8, 1};
        System.out.println(solution.lastStoneWeightII(stones));
    }
}
