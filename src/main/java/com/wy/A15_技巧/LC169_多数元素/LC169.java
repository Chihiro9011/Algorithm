package com.wy.A15_技巧.LC169_多数元素;

//复杂度n
class Solution {
    public int majorityElement(int[] nums) {
        int votes = 0;
        int ret = nums[0];
        for (int num : nums) {
            if (votes == 0) ret = num;
            votes += (ret == num ? 1 : -1);
        }
        return ret;
    }
}

public class LC169 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 2, 2, 2, 4, 5, 6, 7};
        System.out.println(solution.majorityElement(nums));
    }
}
