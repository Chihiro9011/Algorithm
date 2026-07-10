package com.wy.A14_动态规划.子序列子串问题.D_LC718_最长公共子串;

//复杂度mn
class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int ret = 0;
        int[][] dp = new int[nums1.length + 1][nums2.length + 1];
        //initial
        for (int i = 1; i <= nums1.length; i++) {
            for (int j = 1; j <= nums2.length; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    ret = Math.max(ret, dp[i][j]);
                }
            }
        }
        return ret;
    }
}

public class LC718 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {2, 3, 5, 7, 4};
        int[] nums2 = {1, 5, 6, 3, 5, 7};
        System.out.println(solution.findLength(nums1, nums2));
    }
}
