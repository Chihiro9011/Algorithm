package com.wy.A14_动态规划.背包问题.背包完全.LC279_完全平方数;

//装满背包，求物品的最少数量
//复杂度mn，m=find(n)
class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        //第一行无意义，直接初始化第二行
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }
        for (int i = 2; i <= find(n); i++) {
            for (int j = i * i; j <= n; j++) {
                dp[j] = Math.min(dp[j], dp[j - i * i] + 1);
            }
        }
        return dp[n];
    }
    //找到小于等于n的最大的完全平方数，开根号
    private int find(int n) {
        for (int i = 1; i < n; i++) {
            if (i * i > n)
                return i - 1;
        }
        return 1;
    }
}

public class LC279 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 13;
        System.out.println(solution.numSquares(n));
    }
}
