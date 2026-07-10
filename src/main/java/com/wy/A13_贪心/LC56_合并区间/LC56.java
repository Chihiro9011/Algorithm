package com.wy.A13_贪心.LC56_合并区间;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//复杂度nlogn，来自数组排序
class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 1) return intervals;
        List<int[]> ret = new ArrayList<>();
        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= intervals[i - 1][1]) {
                intervals[i][0] = Math.min(intervals[i - 1][0], intervals[i][0]);
                intervals[i][1] = Math.max(intervals[i - 1][1], intervals[i][1]);
            } else {
                ret.add(intervals[i - 1]);
            }
            if (i == intervals.length - 1) {
                ret.add(intervals[i]);
            }
        }
        return ret.toArray(new int[ret.size()][]);
    }
}

public class LC56 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(solution.merge(intervals)));
    }
}
