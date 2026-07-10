package com.wy.A08_图论.岛屿问题.LC463_岛屿周长;

class Solution {
    public int islandPerimeter(int[][] grid) {
        int islandNum = 0;
        int edgeNum = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    islandNum++;
                    if (i > 0 && grid[i - 1][j] == 1) edgeNum++;
                    if (j > 0 && grid[i][j - 1] == 1) edgeNum++;
                }
            }
        }
        return islandNum * 4 - edgeNum * 2;
    }
}

public class LC463 {
}
