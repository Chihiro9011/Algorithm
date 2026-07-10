package com.wy.A08_图论.Dijkstra;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int dijkstra(List<int[]>[] grid) {
        int n = grid.length - 1;
        //记录每个节点到原点的最小距离
        int[] minDist = new int[n + 1];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[1] = 0;
        //记录节点是否已经加入最短路径
        boolean[] isVisited = new boolean[n + 1];
        //记录当前路径能够到达的、未访问过的节点，到原点的距离
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((o1, o2) -> o1[1] - o2[1]);
        minHeap.offer(new int[]{1, 0});
        while (!minHeap.isEmpty()) {
            //1.找当前路径能够到达的、未访问过的，到原点最近的节点
            int[] curr = minHeap.poll();
            //2.将该节点加入最短路径
            isVisited[curr[0]] = true;
            //3.更新该节点能够到达的、未访问过的节点到原点的最短距离
            for (int[] to : grid[curr[0]]) {
                if (!isVisited[to[0]] && minDist[to[0]] > minDist[curr[0]] + to[1]) {
                    minDist[to[0]] = minDist[curr[0]] + to[1];
                    minHeap.offer(new int[]{to[0], minDist[to[0]]});
                }
            }
        }
        return minDist[n] == Integer.MAX_VALUE ? -1 : minDist[n];
    }
}
