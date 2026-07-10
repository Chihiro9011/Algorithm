package com.wy.面试.排序算法;

import java.util.Random;

class QuickSort {
    private Random random = new Random();
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void sort(int[] nums, int low, int high) {
        if (low > high) return;
        //
        int randomIndex = random.nextInt(high - low + 1) + low;
        swap(nums, low, randomIndex);
        //
        int pivot = nums[low];
        int lt = low;//lt是相等的起始位置
        int gt = high;//gt是没有处理的最后边界
        int i = low + 1;
        //
        while (i <= gt) {
            if (nums[i] == pivot) {
                i++;
            } else if (nums[i] < pivot) {
                swap(nums, i, lt);
                i++;
                lt++;
            } else {
                swap(nums, i, gt);
                gt--;
            }
        }
        //
        sort(nums, low, lt - 1);
        sort(nums, gt + 1, high);
    }
}
