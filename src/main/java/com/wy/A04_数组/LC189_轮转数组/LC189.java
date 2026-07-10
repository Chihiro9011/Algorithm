package com.wy.A04_数组.LC189_轮转数组;

import java.util.Arrays;

//复杂度n
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        //实际轮转次数
        int trueK = k % n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, trueK - 1);
        reverse(nums, trueK, n - 1);
    }

    private void reverse(int[] nums, int i, int j) {
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
}

public class LC189 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        solution.rotate(nums, k);
        System.out.println(Arrays.toString(nums));
    }
}
