package com.wy.A09_回溯.LC131_分割回文串;

import java.util.ArrayList;
import java.util.List;

class Solution {
    List<List<String>> ret = new ArrayList<>();
    List<String> path = new ArrayList<>();

    public List<List<String>> partition(String s) {
        backtracking(s, 0);
        return ret;
    }

    private void backtracking(String s, int startIndex) {
        if (startIndex == s.length()) {
            ret.add(new ArrayList<>(path));
            return;
        }
        for (int i = startIndex; i < s.length(); i++) {
            String sub = s.substring(startIndex, i + 1);
            if (!isValid(sub))
                continue;
            path.add(sub);
            backtracking(s, i + 1);
            path.removeLast();
        }
    }

    private boolean isValid(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}

public class LC131 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "aab";
        System.out.println(solution.partition(s));
    }
}
