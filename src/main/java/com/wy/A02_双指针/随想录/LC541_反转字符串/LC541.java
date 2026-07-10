package com.wy.A02_双指针.随想录.LC541_反转字符串;

//复杂度n
class Solution {
    public String reverseStr(String s, int k) {
        char[] sArray = s.toCharArray();
        for (int i = 0; i < sArray.length; i += 2 * k) {
            int j = Math.min(i + k - 1, sArray.length - 1);
            reverse(sArray, i, j);
        }
        return new String(sArray);
    }
    private void reverse(char[] sArray, int i, int j) {
        while (i < j) {
            char temp = sArray[i];
            sArray[i] = sArray[j];
            sArray[j] = temp;
            i++;
            j--;
        }
    }
}

public class LC541 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abcdefg";
        int k = 2;
        System.out.println(solution.reverseStr(s, k));
    }
}
