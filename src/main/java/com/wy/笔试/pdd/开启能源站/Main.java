package com.wy.笔试.pdd.开启能源站;

import java.util.*;
import java.io.*;

public class Main {
    private static List<Integer>[] graph;
    private static Set<Integer> set;

    private static long getDistance2(int x1, int y1, int x2, int y2) {
        return (long) (x1 - x2) * (x1 - x2) + (long) (y1 - y2) * (y1 - y2);
    }

    private static void dfs(int id) {
        if (set.contains(id)) return;
        set.add(id);
        for (Integer node : graph[id]) {
            dfs(node);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int testGroupNum = Integer.parseInt(st1.nextToken());
        for (int k = 0; k < testGroupNum; k++) {
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st2.nextToken());
            List<int[]> nodes = new ArrayList<>();
            // 获取所有的节点
            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());
                nodes.add(new int[] {x, y, r});
            }
            // 构造图
            graph = new ArrayList[n];
            for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                int[] node = nodes.get(i);
                int x1 = node[0];
                int y1 = node[1];
                int r = node[2];
                for (int j = 0; j < n; j++) {
                    if (i == j) continue;
                    int x2 = nodes.get(j)[0];
                    int y2 = nodes.get(j)[1];
                    long distance = getDistance2(x1, y1, x2, y2);
                    if ((long) r * r >= distance) graph[i].add(j);
                }
            }
            // 哪一个节点 可达的节点数 最多
            int res = 0;
            for (int i = 0; i < n; i++) {
                set = new HashSet<>();
                dfs(i);
                res = Math.max(res, set.size());
            }
            bw.write(String.valueOf(res) + "\n");
        }
        br.close();
        bw.close();
    }
}