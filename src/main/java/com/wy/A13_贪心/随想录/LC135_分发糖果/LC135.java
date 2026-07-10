package com.wy.A13_贪心.随想录.LC135_分发糖果;

import java.util.Arrays;

class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] left = new int[n];
        Arrays.fill(left, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1])
                left[i] = left[i - 1] + 1;
        }
        int[] right = new int[n];
        Arrays.fill(right, 1);
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1])
                right[i] = right[i + 1] + 1;
        }
        int ret = 0;
        for (int i = 0; i < n; i++) {
            ret += Math.max(left[i], right[i]);
        }
        return ret;
    }
}

public class LC135 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] ratings = {1, 2, 87, 87, 87, 2, 1};
        System.out.println(solution.candy(ratings));
    }
}
