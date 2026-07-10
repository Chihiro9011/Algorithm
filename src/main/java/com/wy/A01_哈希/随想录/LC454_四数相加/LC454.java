package com.wy.A01_哈希.随想录.LC454_四数相加;

import java.util.HashMap;
import java.util.Map;

//复杂度n1·n2+n3·n4
class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                map.compute(nums1[i] + nums2[j], (k, v) -> v == null ? 1 : v + 1);
            }
        }
        int ret = 0;
        for (int i = 0; i < nums3.length; i++) {
            for (int j = 0; j < nums4.length; j++) {
                ret += map.getOrDefault(- nums3[i] - nums4[j], 0);
            }
        }
        return ret;
    }
}

public class LC454 {
    public static void main(String[] args) {

    }
}
