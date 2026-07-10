package com.wy.A05_矩阵.LC54_螺旋矩阵;

import java.util.ArrayList;
import java.util.List;

//复杂度mn
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ret = new ArrayList<>();
        int loop = 1;
        int m = matrix.length, n = matrix[0].length;
        //转一圈会消耗两行两列
        while (loop <= Math.min(m, n) / 2) {
            int i = loop - 1, j = loop - 1;
            //上
            for (; j < n - loop; j++) {
                ret.add(matrix[i][j]);
            }
            //右
            for (; i < m - loop; i++) {
                ret.add(matrix[i][j]);
            }
            //下
            for (; j >= loop; j--) {
                ret.add(matrix[i][j]);
            }
            //左
            for (; i >= loop; i--) {
                ret.add(matrix[i][j]);
            }
            loop++;
        }
        //多一行、多一列的情况
        if (n >= m && m % 2 == 1) {
            int i = m / 2;
            for (int j = i; j < n - loop + 1; j++) {
                ret.add(matrix[i][j]);
            }
        } else if (m > n && n % 2 == 1) {
            int j = n / 2;
            for (int i = j; i < m - loop + 1; i++) {
                ret.add(matrix[i][j]);
            }
        }
        return ret;
    }
}

public class LC54 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(solution.spiralOrder(matrix));
    }
}
