package com.wy.A08_图论.岛屿问题.LC827_最大人工岛屿;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    int count = 0;
    int mark = 2;//0是水1是陆地，陆地编号从2开始
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private void dfs(int[][] grid, boolean[][] visited, int x, int y) {
        if (visited[x][y] || grid[x][y] == 0) return;
        visited[x][y] = true;
        count++;
        grid[x][y] = mark;
        for (int i = 0; i < 4; i++) {
            int nextX = x + dir[i][0];
            int nextY = y + dir[i][1];
            if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
            dfs(grid, visited, nextX, nextY);
        }
    }

    public int largestIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        Map<Integer, Integer> map = new HashMap<>();//存储（陆地编号：陆地面积）
        boolean isAllGrid = true;//debug只有陆地的情况
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) isAllGrid = false;
                if (!visited[i][j] && grid[i][j] == 1) {
                    count = 0;
                    dfs(grid, visited, i, j);
                    map.put(mark, count);
                    mark++;
                }
            }
        }
        if (isAllGrid) return m * n;
        int ret = 1;
        Set<Integer> set = new HashSet<>();//存储每一块水周围的陆地编号
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    set.clear();
                    int currCount = 1;//将当前的水变为陆地
                    for (int k = 0; k < 4; k++) {
                        int nextX = i + dir[k][0];
                        int nextY = j + dir[k][1];
                        if (nextX < 0 || nextX >= grid.length || nextY < 0 || nextY >= grid[0].length) continue;
                        int currMark = grid[nextX][nextY];
                        if (set.contains(currMark) || !map.containsKey(currMark)) continue;
                        set.add(currMark);
                        currCount += map.get(currMark);
                    }
                    ret = Math.max(ret, currCount);
                }
            }
        }
        return ret;
    }
}

public class LC827 {
    public static void main(String[] args) {

    }
}
