package com.wy.A04_数组.LC560_和为K的子数组;

import java.util.HashMap;
import java.util.Map;

//复杂度n
class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefixSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ret = 0;
        for (int num : nums) {
            prefixSum += num;
            ret += map.getOrDefault(prefixSum - k, 0);
            map.compute(prefixSum, (key, value) -> value == null ? 1 : value + 1);
        }
        return ret;
    }
}

public class LC560 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3};
        int k = 3;
        System.out.println(solution.subarraySum(nums, k));
    }
}
