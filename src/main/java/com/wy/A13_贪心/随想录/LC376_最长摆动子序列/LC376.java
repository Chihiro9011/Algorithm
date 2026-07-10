package com.wy.A13_贪心.随想录.LC376_最长摆动子序列;

class Solution {
    public int wiggleMaxLength(int[] nums) {
        int ret = 1;//默认最后一个是
        int leftDiff = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            int rightDiff = nums[i + 1] - nums[i];
            if ((leftDiff <= 0 && rightDiff > 0) || (leftDiff >= 0 && rightDiff < 0)) {
                ret++;
                leftDiff = rightDiff;
            }
        }
        return ret;
    }
}

public class LC376 {
    public static void main(String[] args) {

    }
}
