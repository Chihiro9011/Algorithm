package com.wy.A08_图论.Floyd;

class Solution {
    //grid中无边使用0x3f3f3f3f来表示
    public int[][] Floyd(int[][] grid) {
        int n = grid.length - 1;
        int[][] dp = new int[n + 1][n + 1];
        //初始化第0层
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = grid[i][j];
            }
        }
        //从第一层开始，向上不断更新
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k][j]);
                }
            }
        }
        return dp;
    }
}
