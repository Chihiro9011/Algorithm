package com.wy.A03_滑动窗口.LC239_滑动窗口的最大值;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

//复杂度n
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ret = new int[nums.length - k + 1];
        //维护一个单调队列，保证队首是当前窗口最大值的索引
        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            //新加入元素，要维护队列的单调性
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            //确保队首这个索引在当前窗口内
            if (deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            //形成的窗口长度达到k开始记录
            if (i >= k - 1) {
                ret[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return ret;
    }
}

public class LC239 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println(Arrays.toString(solution.maxSlidingWindow(nums, k)));
    }
}
