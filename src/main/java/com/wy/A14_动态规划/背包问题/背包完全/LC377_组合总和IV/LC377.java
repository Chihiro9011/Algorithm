package com.wy.A14_动态规划.背包问题.背包完全.LC377_组合总和IV;

//装满背包，求物品的排列数
//复杂度mn，m=target
class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        //初始化第一列
        dp[0] = 1;
        for (int j = 1; j <= target; j++) {
            for (int i = 0; i < nums.length; i++) {
                if (j >= nums[i])
                    dp[j] = dp[j] + dp[j - nums[i]];
            }
        }
        return dp[target];
    }
}

public class LC377 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3};
        int target = 4;
        System.out.println(solution.combinationSum4(nums, target));
    }
}
