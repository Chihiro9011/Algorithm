package com.wy.A09_回溯.LC51_N皇后;

import java.util.*;

class Solution {
    List<List<String>> ret = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        backtracking(board, 0);
        return ret;
    }

    //row代表放到第几行了
    private void backtracking(char[][] board, int row) {
        if (row == board.length) {
            ret.add(transform(board));
            return;
        }
        for (int j = 0; j < board.length; j++) {
            if (!isValid(board, row, j)) continue;
            board[row][j] = 'Q';
            backtracking(board, row + 1);
            board[row][j] = '.';

        }
    }

    private boolean isValid(char[][] board, int row, int col) {
        for (int j = 0; j < col; j++) {
            if (board[row][j] == 'Q') return false;
        }
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        int i = row, j = col;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i--;
            j--;
        }
        i = row;
        j = col;
        while (i >= 0 && j < board.length) {
            if (board[i][j] == 'Q') return false;
            i--;
            j++;
        }
        return true;
    }

    private List<String> transform(char[][] board) {
        List<String> list = new ArrayList<>();
        for (char[] chs : board) {
            list.add(new String(chs));
        }
        return list;
    }
}

public class LC51 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 4;
        System.out.println(solution.solveNQueens(n));
    }
}
