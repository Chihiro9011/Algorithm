package com.wy.A13_贪心.LC763_划分字母区间;

import java.util.ArrayList;
import java.util.List;

//复杂度n
class Solution {
    public List<Integer> partitionLabels(String s) {
        //统计每个字符出现的最远位置
        char[] sArray = s.toCharArray();
        int[] range = new int[26];
        for (int i = 0; i < sArray.length; i++) {
            range[sArray[i] - 'a'] = i;
        }
        //维护maxRight
        List<Integer> ret = new ArrayList<>();
        int left = 0, maxRight = 0;
        for (int i = 0; i < sArray.length; i++) {
            maxRight = Math.max(maxRight, range[sArray[i] - 'a']);
            if (i == maxRight) {
                ret.add(maxRight - left + 1);
                left = maxRight + 1;
            }
        }
        return ret;
    }
}

public class LC763 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "ababcbacadefegdehijhklij";
        System.out.println(solution.partitionLabels(s));
    }
}
