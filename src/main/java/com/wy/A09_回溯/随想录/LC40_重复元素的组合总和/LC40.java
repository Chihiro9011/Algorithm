package com.wy.A09_回溯.随想录.LC40_重复元素的组合总和;

import java.util.*;

//有重复元素，但是只能使用一次
class Solution {
    List<List<Integer>> ret = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    int sum = 0;
    boolean[] used;

    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        used = new boolean[nums.length];
        backtracking(nums, target, 0);
        return ret;
    }

    private void backtracking(int[] nums, int target, int startIndex) {
        if (sum == target) {
            ret.add(new ArrayList<>(path));
            return;
        }
        if (sum > target) return;
        for (int i = startIndex; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            sum += nums[i];
            path.add(nums[i]);
            backtracking(nums, target, i + 1);
            used[i] = false;
            sum -= nums[i];
            path.removeLast();
        }
    }
}

public class LC40 {
    public static void main(String[] args) {

    }
}
