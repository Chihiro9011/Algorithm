package com.wy.A10_二分查找.LC34_排序数组中找元素的起始位置;

import java.util.Arrays;

//logn
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ret = {-1, -1};
        int i = 0, j = nums.length - 1;
        while (i <= j) {
            int m = i + (j - i) / 2;
            if (nums[m] < target) {
                i = m + 1;
            } else if (nums[m] > target) {
                j = m - 1;
            } else {
                int retLeft = m, retRight = m;
                while (retLeft >= 0 && nums[retLeft] == target) {
                    retLeft--;
                }
                while (retRight < nums.length && nums[retRight] == target) {
                    retRight++;
                }
                ret[0] = retLeft + 1;
                ret[1] = retRight - 1;
                break;
            }
        }
        return ret;
    }
}

public class LC34 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 3, 4, 6, 6, 6, 9};
        int target = 6;
        System.out.println(Arrays.toString(solution.searchRange(nums, target)));
    }
}
