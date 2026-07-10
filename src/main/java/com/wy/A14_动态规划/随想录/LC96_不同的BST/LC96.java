package com.wy.A14_动态规划.随想录.LC96_不同的BST;

//复杂度n2
class Solution {
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= i - 1; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
            }
        }
        return dp[n];
    }
}

public class LC96 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 3;
        System.out.println(solution.numTrees(n));
    }
}
