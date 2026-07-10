package com.wy.A03_滑动窗口.LC03_无重复字符的最长子串;

import java.util.HashMap;
import java.util.Map;

//复杂度n
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ret = 0;
        char[] chars = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        int start = 0, end = 0;
        for (; end < chars.length; end++) {
            if (map.containsKey(chars[end])) {
                //防止start回退
                start = Math.max(map.get(chars[end]) + 1, start);
            }
            map.put(chars[end], end);
            ret = Math.max(ret, end - start + 1);
        }
        return ret;
    }
}

public class LC03 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s1 = "abba";
        System.out.println(solution.lengthOfLongestSubstring(s1));
    }
}
