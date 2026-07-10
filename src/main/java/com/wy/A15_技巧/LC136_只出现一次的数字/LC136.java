package com.wy.A15_技巧.LC136_只出现一次的数字;

//复杂度n
class Solution {
    public int singleNumber(int[] nums) {
        int ret = 0;
        for (int num : nums) {
            ret ^= num;
        }
        return ret;
    }
}

public class LC136 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 2, 4, 4, 6, 6, 8};
        System.out.println(solution.singleNumber(nums));
    }
}
