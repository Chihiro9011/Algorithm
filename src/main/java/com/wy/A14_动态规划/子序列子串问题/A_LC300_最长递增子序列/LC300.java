package com.wy.A14_动态规划.子序列子串问题.A_LC300_最长递增子序列;

//复杂度n2
class Solution {
    public int lengthOfLIS(int[] nums) {
        int ret = 1;
        int[] dp = new int[nums.length];
        dp[0] = 1;
        for (int j = 1; j < nums.length; j++) {
            int maxLen = 1;
            for (int i = 0; i < j; i++) {
                if (nums[j] > nums[i]) {
                    maxLen = Math.max(maxLen, dp[i] + 1);
                }
            }
            dp[j] = maxLen;
            ret = Math.max(ret, dp[j]);
        }
        return ret;
    }
}

public class LC300 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(solution.lengthOfLIS(nums));
    }
}
