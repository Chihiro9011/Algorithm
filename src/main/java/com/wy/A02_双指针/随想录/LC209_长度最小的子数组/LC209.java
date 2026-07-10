package com.wy.A02_双指针.随想录.LC209_长度最小的子数组;

//复杂度n
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ret = 0x3f3f3f3f;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                ret = Math.min(ret, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return ret == 0x3f3f3f3f ? 0 : ret;
    }
}

public class LC209 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int target = 7;
        int[] nums = {2, 3, 1, 2, 4, 3};
        System.out.println(solution.minSubArrayLen(target, nums));
    }
}
