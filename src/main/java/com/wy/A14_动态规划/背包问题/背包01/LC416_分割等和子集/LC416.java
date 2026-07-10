package com.wy.A14_动态规划.背包问题.背包01.LC416_分割等和子集;

//固定背包容量，能不能装满
//复杂度nm，m是sum / 2
class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 == 1) return false;
        int bagSize = sum / 2;
        int[] dp = new int[bagSize + 1];
        for (int j = 0; j <= bagSize; j++) {
            dp[j] = j >= nums[0] ? nums[0] : 0;
        }
        for (int i = 1; i < nums.length; i++) {
            for (int j = bagSize; j >= nums[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - nums[i]] + nums[i]);
            }
        }
        return dp[bagSize] == bagSize;
    }
}

public class LC416 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 5, 5, 11};
        int[] nums2 = {1, 2, 3, 3};
        System.out.println(solution.canPartition(nums1));
        System.out.println(solution.canPartition(nums2));
    }
}
