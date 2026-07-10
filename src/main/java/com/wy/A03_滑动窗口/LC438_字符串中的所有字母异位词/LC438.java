package com.wy.A03_滑动窗口.LC438_字符串中的所有字母异位词;

import java.util.*;

//复杂度n
class Solution {
    public List<Integer> findAnagrams(String s, String t) {
        List<Integer> ret = new ArrayList<>();
        if (s.length() < t.length()) {
            return ret;
        }
        char[] s1 = s.toCharArray(), t1 = t.toCharArray();
        int[] sMap = new int[26], tMap = new int[26];
        for (int i = 0; i < t1.length; i++) {
            tMap[t1[i] - 'a']++;
        }
        int left = 0;
        for (int right = 0; right < s1.length; right++) {
            sMap[s1[right] - 'a']++;
            if (right < t1.length - 1) continue;
            if (Arrays.equals(sMap, tMap)) {
                ret.add(left);
            }
            sMap[s1[left] - 'a']--;
            left++;
        }
        return ret;
    }
}

public class LC438 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(solution.findAnagrams(s, p));
    }
}
