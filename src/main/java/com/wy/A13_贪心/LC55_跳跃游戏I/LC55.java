package com.wy.A13_贪心.LC55_跳跃游戏I;

//复杂度n
class Solution {
    public boolean canJump(int[] nums) {
        int maxRight = 0;
        for (int i = 0; i < nums.length; i++) {
            //首先判断这个位置能不能到
            if (i > maxRight) break;
            //能到再去做更新
            maxRight = Math.max(maxRight, i + nums[i]);
            //更新完判断是否满足要求
            if (maxRight >= nums.length - 1)
                return true;
        }
        return false;
    }
}

public class LC55 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {3, 2, 1, 0, 4};
        System.out.println(solution.canJump(nums));
    }
}
