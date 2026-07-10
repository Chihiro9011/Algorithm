package com.wy.A08_图论.LC994_腐烂的橘子;

import java.util.ArrayList;
import java.util.List;

//复杂度mn
class Solution {
    int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        List<int[]> rotten = new ArrayList<>();//记录每一轮新增的腐烂位置
        int fresh = 0;//记录新鲜橘子数量
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2)
                    rotten.add(new int[]{i, j});
                else if (grid[i][j] == 1)
                    fresh++;
            }
        }
        int ret = 0;
        while (fresh > 0 && !rotten.isEmpty()) {
            ret++;
            List<int[]> temp = rotten;
            rotten = new ArrayList<>();
            for (int[] pos : temp) {
                for (int i = 0; i < 4; i++) {
                    int x = pos[0] + dir[i][0];
                    int y = pos[1] + dir[i][1];
                    if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length)
                        continue;
                    if (grid[x][y] == 1) {
                        grid[x][y] = 2;
                        fresh--;
                        rotten.add(new int[]{x, y});
                    }
                }
            }
        }
        return fresh > 0 ? -1 : ret;
    }
}

public class LC994 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        System.out.println(solution.orangesRotting(grid));
    }
}
