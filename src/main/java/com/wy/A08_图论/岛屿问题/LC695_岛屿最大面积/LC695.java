package com.wy.A08_图论.岛屿问题.LC695_岛屿最大面积;

class Solution {
    int count;
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private void dfs(int[][] grid, boolean[][] visited, int x, int y) {
        if (grid[x][y] == 0 || visited[x][y])
            return;
        visited[x][y] = true;
        count++;
        for (int i = 0; i < 4; i++) {
            int nextX = x + dir[i][0];
            int nextY = y + dir[i][1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length)
                continue;
            dfs(grid, visited, nextX, nextY);
        }
    }

    public int maxAreaOfIsland(int[][] grid) {
        int ret = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    count = 0;
                    dfs(grid, visited, i, j);
                    ret = Math.max(ret, count);
                }
            }
        }
        return ret;
    }
}

public class LC695 {
    public static void main(String[] args) {

    }
}
