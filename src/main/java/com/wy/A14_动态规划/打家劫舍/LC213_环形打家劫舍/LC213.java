package com.wy.A14_动态规划.打家劫舍.LC213_环形打家劫舍;

//复杂度n
class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1)
            return nums[0];
        else return Math.max(linearRob(nums, 0, nums.length - 2), linearRob(nums, 1, nums.length - 1));
    }
    private int linearRob(int[] nums, int i, int j) {
        if (i == j) return nums[i];
        int[] dp = new int[j - i + 1];
        dp[0] = nums[i];
        dp[1] = Math.max(nums[i], nums[i + 1]);
        for (int k = 2; k < dp.length; k++) {
            dp[k] = Math.max(dp[k - 1], dp[k - 2] + nums[i + k]);
        }
        return dp[dp.length - 1];
    }
}

public class LC213 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 1};
        System.out.println(solution.rob(nums));
    }
}
