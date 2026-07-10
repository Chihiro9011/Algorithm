package com.wy.A10_二分查找.LC35_搜索插入位置;

//logn
class Solution {
    public int searchInsert(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        while (i <= j) {
            int m = i + (j - i) / 2;
            if (nums[m] < target) {
                i = m + 1;
            } else if (nums[m] > target) {
                j = m - 1;
            } else {
                return m;
            }
        }
        //如果目标值不存在于数组中，那么i就是它应该插入的位置
        return i;
    }
}

public class LC35 {
    public static void main(String[] args) {

    }
}
