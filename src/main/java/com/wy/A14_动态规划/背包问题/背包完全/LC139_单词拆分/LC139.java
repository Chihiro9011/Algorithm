package com.wy.A14_动态规划.背包问题.背包完全.LC139_单词拆分;

import java.util.ArrayList;
import java.util.List;

//完全背包求排列数的变体，dp[i][j]的含义：使用0-i下标的word，能否排列出s中长度为j的字符串（也就是索引0到j-1的字符串）
//复杂度mn，m=s.length()，n=wordDict.size()
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length() + 1];
        //初始化第一列
        dp[0] = true;
        for (int j = 1; j <= s.length(); j++) {
            for (String word : wordDict) {
                int len = word.length();
                if (j >= len && word.equals(s.substring(j - len, j)) && dp[j - len]) {
                    dp[j] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}

public class LC139 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "leetcode";
        List<String> wordDict = new ArrayList<>();
        wordDict.addAll(List.of("leet", "code"));
        System.out.println(solution.wordBreak(s, wordDict));
    }
}
