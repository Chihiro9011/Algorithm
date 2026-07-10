package com.wy.A09_回溯.随想录.LC491_非递减子序列;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//复杂度2^n·n
class Solution {
    List<List<Integer>> ret  = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        backtracking(nums, 0);
        return ret;
    }
    private void backtracking(int[] nums, int startIndex) {
        if (path.size() >= 2) {
            ret.add(new ArrayList<>(path));
        }
        if (startIndex >= nums.length) return;
        Set<Integer> set = new HashSet<>();
        for (int i = startIndex; i < nums.length; i++) {
            if (!path.isEmpty() && nums[i] < path.getLast()) continue;
            if(set.contains(nums[i])) continue;
            path.add(nums[i]);
            set.add(nums[i]);
            backtracking(nums, i + 1);
            path.removeLast();
        }
    }
}

public class LC491 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {4, 6, 7, 7};
        System.out.println(solution.findSubsequences(nums));
    }
}
