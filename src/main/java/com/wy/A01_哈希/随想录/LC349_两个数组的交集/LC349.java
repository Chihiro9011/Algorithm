package com.wy.A01_哈希.随想录.LC349_两个数组的交集;

import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        Set<Integer> set2 = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                set2.add(num);
            }
        }
        int[] ret = new int[set2.size()];
        int i = 0;
        for (Integer num : set2) {
            ret[i] = num;
            i++;
        }
        return ret;
    }
}

public class LC349 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3, 4}, nums2 = {3, 8, 9, 1};
        System.out.println(Arrays.toString(solution.intersection(nums1, nums2)));
    }
}
