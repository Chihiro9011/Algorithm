package com.wy.A14_动态规划.子序列子串问题.F_LC152_最大子串乘积;

//复杂度n
class Solution {
    public int maxProduct(int[] nums) {
        int ret = nums[0];
        int[] dpMax = new int[nums.length];
        int[] dpMin = new int[nums.length];
        dpMax[0] = dpMin[0] = nums[0];
        for (int j = 1; j < nums.length; j++) {
            dpMax[j] = Math.max(nums[j], Math.max(dpMax[j - 1] * nums[j], dpMin[j - 1] * nums[j]));
            dpMin[j] = Math.min(nums[j], Math.min(dpMax[j - 1] * nums[j], dpMin[j - 1] * nums[j]));
            ret = Math.max(ret, dpMax[j]);
        }
        return ret;
    }
}

public class LC152 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 3, -2, 4};
        System.out.println(solution.maxProduct(nums));
    }
}
