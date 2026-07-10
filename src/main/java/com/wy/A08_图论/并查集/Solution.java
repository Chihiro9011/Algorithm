package com.wy.A08_图论.并查集;

class Solution {
    private int[] father;
    private void init(int n) {
        father = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            father[i] = i;
        }
    }
    //寻根
    private int find(int x) {
        if (father[x] == x)
            return x;
        //路径压缩
        father[x] = find(father[x]);
        return father[x];
    }
    //x的根 -> y的根
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY)
            return;
        father[rootX] = rootY;
    }
    //根如果相同就在一个集合中
    private boolean isSame(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        return rootX == rootY;
    }
}
