package com.wy.A02_双指针.LC31_下一个排列;

import java.util.Arrays;

//复杂度n
class Solution {
    public void nextPermutation(int[] nums) {
        //1.从右向左，找第一个小于相邻数字的位置x
        int n = nums.length;
        int x = n - 2;
        while (x >= 0 && nums[x] >= nums[x + 1]) {
            x--;
        }
        //2.找x右侧最小的比x大的位置y
        if (x >= 0) {
            int y = n - 1;
            while (nums[y] <= nums[x]) {
                y--;
            }
            swap(nums, x, y);
        }
        //3.让新的y左侧变成最小的排列，由于y右侧是递减的，只需要将y右侧反转即可
        reverse(nums, x + 1, n - 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int i, int j) {
        while (i < j) {
            swap(nums, i, j);
            i++;
            j--;
        }
    }
}

public class LC31 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3, 4};
        solution.nextPermutation(nums1);
        System.out.println(Arrays.toString(nums1));

        int[] nums2 = {4, 3, 2, 1};
        solution.nextPermutation(nums2);
        System.out.println(Arrays.toString(nums2));
    }
}
