package com.wy.A09_回溯.LC22_括号生成;

import java.util.ArrayList;
import java.util.List;

class Solution {
    List<String> ret = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> generateParenthesis(int n) {
        backtracking(n, 0, 0);
        return ret;
    }
    private void backtracking(int n, int left, int right) {
        if (right == n) {
            ret.add(path.toString());
            return;
        }
        if (left < n) {
            int len = path.length();
            path.append("(");
            backtracking(n, left + 1, right);
            path.setLength(len);
        }
        if (right < left) {
            int len = path.length();
            path.append(")");
            backtracking(n, left, right + 1);
            path.setLength(len);
        }
    }
}

public class LC22 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 3;
        System.out.println(solution.generateParenthesis(n));
    }
}
