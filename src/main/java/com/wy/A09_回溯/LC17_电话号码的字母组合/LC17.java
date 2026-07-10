package com.wy.A09_回溯.LC17_电话号码的字母组合;

import java.util.ArrayList;
import java.util.List;

//复杂度n·4^n
class Solution {
    String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    List<String> ret = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> letterCombinations(String digits) {
        backtracking(digits.toCharArray(), 0);
        return ret;
    }
    private void backtracking(char[] digits, int idx) {
        if (path.length() == digits.length) {
            ret.add(path.toString());
            return;
        }
        char[] temp = map[digits[idx] - '0'].toCharArray();
        for (int i = 0; i < temp.length; i++) {
            path.append(temp[i]);
            backtracking(digits, idx + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}

public class LC17 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String digits = "23";
        System.out.println(solution.letterCombinations(digits));
    }
}
