package com.wy.A12_堆.LC215_数组中第K大的元素;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

//堆排序，复杂度nlogk，堆插入弹出的复杂度为logk，共有n次
class Solution1 {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int i = 0; i < k; i++) {
            minHeap.offer(nums[i]);
        }
        for (int i = k; i < nums.length; i++) {
            if (nums[i] > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(nums[i]);
            }
        }
        return minHeap.peek();
    }
}

//快速排序，复杂度n，第一次n，第二次n/2，······
class Solution2 {
    public int findKthLargest(int[] nums, int k) {
        List<Integer> numsList = new ArrayList<>();
        for (int num : nums) {
            numsList.add(num);
        }
        return quickSelect(numsList, k);
    }

    private int quickSelect(List<Integer> nums, int k) {
        Random random = new Random();
        //随机确定基准值解决快速排序的退化问题
        int pivot = nums.get(random.nextInt(nums.size()));
        //快速排序的思想，三路划分递归
        List<Integer> large = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> small = new ArrayList<>();
        for (Integer num : nums) {
            if (num > pivot)
                large.add(num);
            else if (num < pivot)
                small.add(num);
            else
                equal.add(num);
        }
        if (k <= large.size())
            return quickSelect(large, k);
        else if (k > large.size() + equal.size())
            return quickSelect(small, k - large.size() - equal.size());
        else
            return pivot;
    }
}

public class LC215 {
    public static void main(String[] args) {
        Solution2 solution2 = new Solution2();
        int[] nums = {1, 2, 3, 6, 6, 7};
        int k = 4;
        System.out.println(solution2.findKthLargest(nums, k));
    }
}
