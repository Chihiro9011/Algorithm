package com.wy.A14_动态规划.子序列子串问题.B_LC674_最长递增子串;

//复杂度n
class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int ret = 1;
        int[] dp = new int[nums.length];
        dp[0] = 1;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] > nums[j - 1])
                dp[j] = dp[j - 1] + 1;
            else
                dp[j] = 1;
            ret = Math.max(ret, dp[j]);
        }
        return ret;
    }
}

public class LC674 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 1, 6, 4};
        System.out.println(solution.findLengthOfLCIS(nums));
    }
}
