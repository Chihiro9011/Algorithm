package com.wy.A09_回溯.LC79_单词搜索;

class Solution {
    boolean ret = false;
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        char[] wArray = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, wArray, 0, visited);
                if (ret) return true;
            }
        }
        return false;
    }

    private void dfs(char[][] board, int x, int y, char[] word, int idx, boolean[][] visited) {
        if (visited[x][y] || board[x][y] != word[idx]) return;
        if (idx == word.length - 1) {
            ret = true;
            return;
        }
        visited[x][y] = true;
        for (int i = 0; i < 4; i++) {
            int nextX = x + dir[i][0];
            int nextY = y + dir[i][1];
            if (nextX < 0 || nextX >= board.length || nextY < 0 || nextY >= board[0].length) continue;
            dfs(board, nextX, nextY, word, idx + 1, visited);
        }
        visited[x][y] = false;
    }
}

public class LC79 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        String word = "ABCCED";
        System.out.println(solution.exist(board, word));
    }
}
