package com.wy.A08_图论.岛屿问题.LC200_岛屿数量;

import java.util.Deque;
import java.util.LinkedList;

//复杂度mn
class Solution {
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private void dfs(char[][] grid, boolean[][] visited, int x, int y) {
        if (grid[x][y] == '0' || visited[x][y])
            return;
        visited[x][y] = true;
        for (int i = 0; i < 4; i++) {
            int nextX = x + dir[i][0];
            int nextY = y + dir[i][1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length)
                continue;
            dfs(grid, visited, nextX, nextY);
        }
    }

    private void bfs(char[][] grid, boolean[][] visited, int x, int y) {
        Deque<int[]> queue = new LinkedList<>();//存储访问位置
        queue.offer(new int[]{x, y});
        visited[x][y] = true;
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int i = 0; i < 4; i++) {
                int nextX = curr[0] + dir[i][0];
                int nextY = curr[1] + dir[i][1];
                if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length)
                    continue;
                if (!visited[nextX][nextY] && grid[nextX][nextY] == '1') {
                    queue.offer(new int[]{nextX, nextY});
                    visited[nextX][nextY] = true;
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int ret = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!visited[i][j] && grid[i][j] == '1') {
                    ret++;
                    dfs(grid, visited, i, j);
                }
            }
        }
        return ret;
    }
}

public class LC200 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        char[][] grid = {{'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '1', '0'}};
        System.out.println(solution.numIslands(grid));
    }
}
