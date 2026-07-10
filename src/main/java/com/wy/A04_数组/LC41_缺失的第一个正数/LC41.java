package com.wy.A04_数组.LC41_缺失的第一个正数;

//复杂度n
class Solution {
    public int firstMissingPositive(int[] nums) {
        //分座位问题
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            //用while：当前元素不在应该的位置上，进行交换，换回来的元素可能依然不在应该的位置上
            //nums[i] != nums[nums[i] - 1]：避免重复元素死循环
            while (nums[i] >= 1 && nums[i] <= n && nums[i] != nums[nums[i] - 1]) {
                swap(nums, i, nums[i] - 1);
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }
        return n + 1;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[j];
        nums[j] = nums[i];
        nums[i] = temp;
    }
}

public class LC41 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {-2, 4, 3, 1, 1};
        System.out.println(solution.firstMissingPositive(nums));
    }
}
