package com.wy.A11_栈.LC84_柱状图中的最大矩形;

import java.util.Deque;
import java.util.LinkedList;

//复杂度n
class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] nums = new int[heights.length + 2];
        System.arraycopy(heights, 0, nums, 1, heights.length);
        Deque<Integer> stack = new LinkedList<>();
        int ret = 0;
        for (int i = 0; i < nums.length; i++) {
            if (stack.isEmpty() || nums[i] >= nums[stack.peek()]) {
                stack.push(i);
            } else {
                while (!stack.isEmpty() && nums[i] < nums[stack.peek()]) {
                    int curr = nums[stack.pop()];
                    if (stack.isEmpty()) break;
                    ret = Math.max(ret, curr * (i - stack.peek() - 1));
                }
                stack.push(i);
            }
        }
        return ret;
    }
}

public class LC84 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] heights = {2, 1, 5, 6, 2, 3};
        System.out.println(solution.largestRectangleArea(heights));
    }
}
