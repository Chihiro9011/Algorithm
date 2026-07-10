package com.wy.A14_动态规划.子序列子串问题.E_LC53_最大子串和;

//复杂度n
class Solution {
    public int maxSubArray(int[] nums) {
        int ret = nums[0];
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        for (int j = 1; j < nums.length; j++) {
            dp[j] = Math.max(dp[j - 1] + nums[j], nums[j]);
            ret = Math.max(ret, dp[j]);
        }
        return ret;
    }
}

public class LC53 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(solution.maxSubArray(nums));
    }
}
