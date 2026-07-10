package com.wy.A05_矩阵.LC74_搜索二维矩阵;

//复杂度m+n
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0, j = matrix[0].length - 1;
        while (i < matrix.length && j >= 0) {
            if (matrix[i][j] < target) {
                i++;
            } else if (matrix[i][j] > target) {
                j--;
            } else {
                return true;
            }
        }
        return false;
    }
}

public class LC74 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {21, 23, 24, 26}};
        int target1 = 22;
        int target2 = 23;
        System.out.println(solution.searchMatrix(matrix, target1));
        System.out.println(solution.searchMatrix(matrix, target2));
    }
}
