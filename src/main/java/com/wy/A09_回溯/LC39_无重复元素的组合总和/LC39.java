package com.wy.A09_回溯.LC39_无重复元素的组合总和;

import java.util.ArrayList;
import java.util.List;

//无重复元素，但是每个元素可以使用多次
class Solution {
    List<List<Integer>> ret = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    int sum = 0;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        backtracking(nums, target, 0);
        return ret;
    }

    private void backtracking(int[] nums, int target, int startIndex) {
        if (sum == target) {
            ret.add(new ArrayList<>(path));
            return;
        }
        if (sum > target)
            return;
        for (int i = startIndex; i < nums.length; i++) {
            path.add(nums[i]);
            sum += nums[i];
            backtracking(nums, target, i);
            path.removeLast();
            sum -= nums[i];
        }
    }
}

public class LC39 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2, 3, 6, 7};
        int target = 7;
        System.out.println(solution.combinationSum(nums, target));
    }
}
