package com.wy.A02_双指针.随想录.LC151_反转字符串中的单词;

//复杂度n
class Solution {
    public String reverseWords(String s) {
        StringBuilder res = new StringBuilder();
        char[] sArray = s.toCharArray();
        int right = sArray.length - 1;
        while (true) {
            while (right >= 0 && sArray[right] == ' ') {
                right--;
            }
            if (right < 0) break;
            int left = right;
            while (left >= 0 && sArray[left] != ' ') {
                left--;
            }
            res.append(s, left + 1, right + 1).append(' ');
            right = left;
        }
        return res.toString().trim();
    }
}

public class LC151 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "  the sky   is blue  ";
        System.out.println(solution.reverseWords(s));
    }
}
