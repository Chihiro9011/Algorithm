package com.wy.A02_双指针.LC75_颜色分类;

import java.util.*;

//复杂度n
class Solution {
    public void sortColors(int[] nums) {
        int ptr0 = 0, ptr1 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                swap(nums, ptr0, i);
                if (ptr0 < ptr1) swap(nums, ptr1, i);
                ptr0++;
                ptr1++;
            } else if (nums[i] == 1) {
                swap(nums, ptr1, i);
                ptr1++;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

public class LC75 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 2, 1, 1, 1, 0, 1, 1};
        solution.sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}
