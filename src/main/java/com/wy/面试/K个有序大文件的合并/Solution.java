package com.wy.面试.K个有序大文件的合并;

import java.util.PriorityQueue;

class Node {
    int val;
    int arrayIdx;
    int elementIdx;
    Node(int val, int arrayIdx, int elementIdx) {
        this.val = val;
        this.arrayIdx = arrayIdx;
        this.elementIdx = elementIdx;
    }
}

public class Solution {
    public int[] merge(int[][] arrays) {
        PriorityQueue<Node> minHeap = new PriorityQueue<>(arrays.length, (o1, o2) -> o1.val - o2.val);
        int N = 0;
        for (int i = 0; i < arrays.length; i++) {
            N += arrays[i].length;
            minHeap.offer(new Node(arrays[i][0], i, 0));
        }
        int[] ret = new int[N];
        int index = 0;
        while (!minHeap.isEmpty()) {
            Node node = minHeap.poll();
            ret[index] = node.val;
            index++;
            int nextElementIdx = node.elementIdx + 1;
            if (nextElementIdx < arrays[node.arrayIdx].length) {
                minHeap.offer(new Node(arrays[node.arrayIdx][nextElementIdx], node.arrayIdx, nextElementIdx));
            }
        }
        return ret;
    }
}
