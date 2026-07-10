package com.wy.A10_二分查找.LC153_旋转排序数组的最小值;

//复杂度logn
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int i = 0, j = n - 2;
        while (i <= j) {
            int m = i + (j - i) / 2;
            if (nums[m] > nums[n - 1]) {
                i = m + 1;
            } else if (nums[m] < nums[n - 1]) {
                j = m - 1;
            }
        }
        return nums[i];
    }
}

public class LC153 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(solution.findMin(nums));
    }
}
