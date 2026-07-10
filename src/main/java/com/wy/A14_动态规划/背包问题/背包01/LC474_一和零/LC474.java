package com.wy.A14_动态规划.背包问题.背包01.LC474_一和零;

//装满背包能装多少个
//复杂度lmn，l是strs的长度
class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        int zeroNum = getNum(strs[0], '0'), oneNum = getNum(strs[0], '1');
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i >= zeroNum && j >= oneNum) dp[i][j] = 1;
            }
        }
        for (int k = 1; k < strs.length; k++) {
            zeroNum = getNum(strs[k], '0');
            oneNum = getNum(strs[k], '1');
            for (int i = m; i >= zeroNum; i--) {
                for (int j = n; j >= oneNum; j--) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - zeroNum][j - oneNum] + 1);
                }
            }
        }
        return dp[m][n];
    }

    private int getNum(String s, char target) {
        int cnt = 0;
        for (char ch : s.toCharArray()) {
            if (ch == target) cnt++;
        }
        return cnt;
    }
}

public class LC474 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] strs = {"10", "0001", "111001", "1", "0"};
        int m = 5, n = 3;
        System.out.println(solution.findMaxForm(strs, m, m));
    }
}
