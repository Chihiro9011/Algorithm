package com.wy.A08_图论.最小生成树.Kruskal;

import java.util.Collections;
import java.util.List;

class Edge {
    int x, y;
    int value;

    Edge(int x, int y, int value) {
        this.x = x;
        this.y = y;
        this.value = value;
    }
}

class Solution {
    private int[] father;
    private void init(int n) {
        father = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            father[i] = i;
        }
    }
    private int find(int x) {
        if (x == father[x]) {
            return x;
        }
        father[x] = find(father[x]);
        return father[x];
    }
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) return;
        father[rootX] = rootY;
    }
    private boolean isSame(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        return rootX == rootY;
    }
    public int Kruskal(List<Edge> edges, int n) {
        Collections.sort(edges, (o1, o2) -> o1.value - o2.value);
        init(n);
        int ret = 0;
        for (Edge edge : edges) {
            if (!isSame(edge.x, edge.y)) {
                union(edge.x, edge.y);
                ret += edge.value;
            }
        }
        return ret;
    }
}
