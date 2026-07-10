package com.wy.A08_图论.最小生成树.Prim;

import java.util.Arrays;

class Solution {
    //grid中如果两个节点之间无边，值为Integer.MAX_VALUE
    public int prim(int[][] grid) {
        int n = grid.length - 1;
        //记录每个节点到生成树的最小距离
        int[] minDist = new int[n + 1];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[1] = 0;
        //记录节点是否已经加入生成树
        boolean[] isVisited = new boolean[n + 1];
        //prim主循环n次，表示向生成树中加入n个节点
        int ret = 0;
        for (int i = 1; i <= n; i++) {
            //1.找到生成树最近的非生成树节点
            int curr = -1;
            int currValue = Integer.MAX_VALUE;
            for (int j = 1; j <= n; j++) {
                if (!isVisited[j] && minDist[j] < currValue) {
                    curr = j;
                    currValue = minDist[j];
                }
            }
            //2.将该节点加入生成树
            isVisited[curr] = true;
            ret += minDist[curr];
            //3.更新所有非生成树节点到生成树的最短距离
            for (int j = 1; j <= n; j++) {
                if (!isVisited[j] && minDist[j] > grid[curr][j]) {
                    minDist[j] = grid[curr][j];
                }
            }
        }
        return ret;
    }
}
