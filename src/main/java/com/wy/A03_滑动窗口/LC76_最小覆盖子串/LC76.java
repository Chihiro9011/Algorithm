package com.wy.A03_滑动窗口.LC76_最小覆盖子串;

//复杂度n+m
class Solution {
    public String minWindow(String s, String t) {
        char[] charS = s.toCharArray(), charT = t.toCharArray();
        //统计s的窗口中不符合条件的字符有几个，初始值是t中不同的字符数
        int less = 0;
        int[] sMap = new int[58], tMap = new int[58];
        for (char ch : charT) {
            if (tMap[ch - 'A'] == 0)
                less++;
            tMap[ch - 'A']++;
        }
        int retLeft = -1, retRight = s.length();
        int left = 0, right = 0;
        for (; right < charS.length; right++) {
            //右边进窗口，如果刚进来的字符满足了条件，less--
            sMap[charS[right] - 'A']++;
            if (sMap[charS[right] - 'A'] == tMap[charS[right] - 'A'])
                less--;
            //窗口符合要求，更新答案，并不断缩小窗口
            while (less == 0) {
                //更新
                if (right - left < retRight - retLeft) {
                    retLeft = left;
                    retRight = right;
                }
                //缩小窗口
                if (sMap[charS[left] - 'A'] == tMap[charS[left] - 'A'])
                    less++;
                sMap[charS[left] - 'A']--;
                left++;
            }
        }
        return retLeft == -1 ? "" : s.substring(retLeft, retRight + 1);
    }
}

public class LC76 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "ADOBECODEBANC", t = "ABC";
        System.out.println(solution.minWindow(s, t));

    }
}
