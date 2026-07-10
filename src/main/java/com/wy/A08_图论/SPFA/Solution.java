package com.wy.A08_图论.SPFA;

import java.util.*;

class Solution {
    public int SPFA(List<int[]>[] grid) {
        int n = grid.length - 1;
        //记录每个节点到原点的最小距离
        int[] minDist = new int[n + 1];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[1] = 0;
        //记录节点是否已经在队列中，去重
        boolean[] isInQueue = new boolean[n + 1];
        isInQueue[1] = true;
        //记录刚刚被更新的节点
        Deque<Integer> queue = new LinkedList<>();
        queue.offer(1);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            isInQueue[curr] = false;
            for (int[] to : grid[curr]) {
                if (minDist[to[0]] > minDist[curr] + to[1]) {
                    minDist[to[0]] = minDist[curr] + to[1];
                    if (!isInQueue[to[0]]) {
                        queue.offer(to[0]);
                        isInQueue[to[0]] = true;
                    }
                }
            }
        }
        return minDist[n];
    }
}
