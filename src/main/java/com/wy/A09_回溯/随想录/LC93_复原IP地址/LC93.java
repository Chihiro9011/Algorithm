package com.wy.A09_回溯.随想录.LC93_复原IP地址;

import java.util.ArrayList;
import java.util.List;

//复杂度3^4·n
class Solution {
    int count = 0;
    List<String> ret = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> restoreIpAddresses(String s) {
        if (s.length() < 4 || s.length() > 12) return ret;
        backtracking(s, 0);
        return ret;
    }
    private void backtracking(String s, int idx) {
        if (idx == s.length() && count == 4) {
            ret.add(path.toString());
            return;
        }
        if (count > 4) return;
        for (int i = idx; i < s.length(); i++) {
            String temp = s.substring(idx, i + 1);
            if (!isValid(temp)) continue;
            int len = path.length();
            path.append(temp);
            count++;
            if (count < 4) path.append(".");
            backtracking(s, i + 1);
            path.setLength(len);
            count--;
        }
    }
    private boolean isValid(String s) {
        if (s.length() > 3) return false;
        else if (s.length() != 1 && s.charAt(0) == '0') return false;
        else if (Integer.parseInt(s) > 255) return false;
        else return true;
    }
}

public class LC93 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "25525511135";
        System.out.println(solution.restoreIpAddresses(s));
    }
}
