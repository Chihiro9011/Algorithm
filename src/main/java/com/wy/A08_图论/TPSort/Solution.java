package com.wy.A08_图论.TPSort;

import java.util.*;

class Solution {
    public List<Integer> TPSort(int[][] pres, int n) {
        //统计入度，初始化邻接表
        int[] inDegree = new int[n + 1];
        List<Integer>[] grid = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            grid[i] = new ArrayList<>();
        }
        for (int[] pre : pres) {
            inDegree[pre[1]]++;
            grid[pre[0]].add(pre[1]);
        }
        Deque<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (inDegree[i] == 0)
                queue.offer(i);
        }
        List<Integer> ret = new ArrayList<>();
        while (!queue.isEmpty()) {
            //1.输出入度为0的节点
            int curr = queue.poll();
            ret.add(curr);
            //2.删除该节点，也就是让该节点指向的节点的入度-1
            for (Integer to : grid[curr]) {
                inDegree[to]--;
                if (inDegree[to] == 0)
                    queue.offer(to);
            }
        }
        return ret;
    }
}
