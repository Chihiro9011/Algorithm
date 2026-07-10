package com.wy.A01_哈希.LC128_最长连续子序列;

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ret = 0;//nums可能为空
        for (Integer num : set) {
            if (set.contains(num - 1)) continue;
            int next = num + 1;
            while (set.contains(next)) {
                next++;
            }
            ret = Math.max(ret, next - num);
        }
        return ret;
    }
}

public class LC128 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println(solution.longestConsecutive(nums));
    }
}
