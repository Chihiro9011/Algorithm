package com.wy.A02_双指针.LC11_盛水最多的容器;

//复杂度n
class Solution {
    public int maxArea(int[] height) {
        int ret = 0;
        int left = 0, right = height.length - 1;
        while (left < right) {
            int s = (right - left) * Math.min(height[left], height[right]);
            ret = Math.max(ret, s);
            //移动短板才有可能让水槽变大
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return ret;
    }
}

public class LC11 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(solution.maxArea(height));
    }
}
