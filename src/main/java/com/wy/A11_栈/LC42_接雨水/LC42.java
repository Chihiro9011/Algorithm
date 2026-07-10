package com.wy.A11_栈.LC42_接雨水;

import java.util.*;

//复杂度n
class Solution {
    public int trap(int[] height) {
        int ret = 0;
        Deque<Integer> stack = new LinkedList<>();
        for (int i = 0; i < height.length; i++) {
            if (stack.isEmpty() || height[i] <= height[stack.peek()]) {
                stack.push(i);
            } else {
                while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                    int right = height[i];
                    int curr = height[stack.pop()];
                    //没有成套的三个位置了
                    if (stack.isEmpty())
                        break;
                    int left = height[stack.peek()];
                    ret += (Math.min(left, right) - curr) * (i - stack.peek() - 1);
                }
                stack.push(i);
            }
        }
        return ret;
    }
}

public class LC42 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] height = {4, 2, 0, 3, 2, 5};
        System.out.println(solution.trap(height));
    }
}
