package com.wy.A09_回溯.LC78_无重复元素的子集;

import java.util.ArrayList;
import java.util.List;

//复杂度n·2^n，共有2^n个节点，每个节点复制path需要n
class Solution {
    List<List<Integer>> ret = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        backtracking(nums, 0);
        return ret;
    }

    //无序需要startIndex
    private void backtracking(int[] nums, int startIndex) {
        ret.add(new ArrayList<>(path));
        //优化
        if (startIndex >= nums.length)
            return;
        for (int i = startIndex; i < nums.length; i++) {
            path.add(nums[i]);
            backtracking(nums, i + 1);
            path.removeLast();
        }
    }
}

public class LC78 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3};
        System.out.println(solution.subsets(nums));
    }
}
