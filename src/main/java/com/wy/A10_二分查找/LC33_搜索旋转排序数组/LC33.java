package com.wy.A10_二分查找.LC33_搜索旋转排序数组;

//复杂度logn
class Solution {
    public int search(int[] nums, int target) {
        int minIdx = findMinIdx(nums);
        if (target > nums[nums.length - 1]) {
            return binarySearch(nums, 0, minIdx - 1, target);
        } else {
            return binarySearch(nums, minIdx, nums.length - 1, target);
        }
    }

    private int findMinIdx(int[] nums) {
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
        return i;
    }

    private int binarySearch(int[] nums, int start, int end, int target) {
        int i = start, j = end;
        while (i <= j) {
            int m = i + (j - i) / 2;
            if (nums[m] > target) {
                j = m - 1;
            } else if (nums[m] < target) {
                i = m + 1;
            } else {
                return m;
            }
        }
        return -1;
    }
}

public class LC33 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 1;
        System.out.println(solution.search(nums, target));
    }
}
