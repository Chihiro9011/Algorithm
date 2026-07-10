package com.wy.A14_动态规划.背包问题.背包01.LC494_目标和;

//装满背包有多少种装法
//复杂度nm，m是(sum + target) / 2
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (target > sum || target < -sum || (sum + target) % 2 == 1) {
            return 0;
        }
        int bagSize = (sum + target) / 2;
        int[] dp = new int[bagSize + 1];
        //初始化第一行
        dp[0] = nums[0] == 0 ? 2 : 1;
        for (int j = 1; j < bagSize + 1; j++) {
            dp[j] = j == nums[0] ? 1 : 0;
        }
        for (int i = 1; i < nums.length; i++) {
            for (int j = bagSize; j >= nums[i]; j--)
                dp[j] = dp[j] + dp[j - nums[i]];
        }
        return dp[bagSize];
    }
}

public class LC494 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;
        System.out.println(solution.findTargetSumWays(nums, target));
    }
}
