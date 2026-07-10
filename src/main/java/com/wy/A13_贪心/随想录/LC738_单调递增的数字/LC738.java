package com.wy.A13_贪心.随想录.LC738_单调递增的数字;

class Solution {
    public int monotoneIncreasingDigits(int n) {
        char[] s = String.valueOf(n).toCharArray();
        int flag = s.length;
        for (int i = s.length - 1; i > 0; i--) {
            if (s[i - 1] > s[i]) {
                s[i - 1]--;
                flag = i;
            }
        }
        for (int i = flag; i < s.length; i++) {
            s[i] = '9';
        }
        return Integer.parseInt(String.valueOf(s));
    }
}

public class LC738 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.monotoneIncreasingDigits(877));
    }
}
