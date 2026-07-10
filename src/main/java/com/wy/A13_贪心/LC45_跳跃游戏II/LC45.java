package com.wy.A13_贪心.LC45_跳跃游戏II;

//复杂度n
class Solution {
    public int jump(int[] nums) {
        int count = 0;
        int currMaxRight = 0;
        int nextMaxRight = 0;
        for (int i = 0; i < nums.length; i++) {
            //走到新位置，先维护下一层
            nextMaxRight = Math.max(nextMaxRight, i + nums[i]);
            //如果走到当前层的最右侧（且不是最后的位置），跳到下一层去
            if (i == currMaxRight && i != nums.length - 1) {
                count++;
                currMaxRight = nextMaxRight;
                //跳完发现能到达最后，结束
                if (currMaxRight >= nums.length - 1) break;
            }
        }
        return count;
    }
}

public class LC45 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println(solution.jump(nums));
    }
}
