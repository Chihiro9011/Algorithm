package com.wy.A08_图论.岛屿问题.LC417_高山流水;

import java.util.ArrayList;
import java.util.List;

class Solution {
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private void dfs(int[][] grid, boolean[][] visited, int x, int y) {
        if (visited[x][y])
            return;
        visited[x][y] = true;
        for (int i = 0; i < 4; i++) {
            int nextX = x + dir[i][0];
            int nextY = y + dir[i][1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length)
                continue;
            //反向流
            if (grid[nextX][nextY] < grid[x][y])
                continue;
            dfs(grid, visited, nextX, nextY);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] isFirst = new boolean[m][n];
        boolean[][] isSecond = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            dfs(grid, isFirst, i, 0);
            dfs(grid, isSecond, i, n - 1);
        }
        for (int j = 0; j < n; j++) {
            dfs(grid, isFirst, 0, j);
            dfs(grid, isSecond, m - 1, j);
        }
        List<List<Integer>> ret = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (isFirst[i][j] && isSecond[i][j])
                    ret.add(List.of(i, j));
            }
        }
        return ret;
    }
}

public class LC417 {
    public static void main(String[] args) {

    }
}
