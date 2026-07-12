package com.wy.笔试.美团.小美架炮;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
    private static class Cannon {
        int id, x, y;
        public Cannon(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
        }
    }
    //只需要考虑相对位置
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        Cannon[] cannons = new Cannon[n];
        for (int i = 0 ; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            cannons[i] = new Cannon(i, x, y);
        }
        int[] ans = new int[n];
        //同一行
        Arrays.sort(cannons, (a, b) -> {
            if (a.y == b.y) return a.x - b.x;
            else return a.y - b.y;
        });
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && cannons[j].y == cannons[i].y) {
                j++;
            }
            for (int k = i; k < j; k++) {
                if (k - 2 >= i) ans[cannons[k].id]++;
                if (k + 2 < j) ans[cannons[k].id]++;
            }
            i = j;
        }
        //同一列
        Arrays.sort(cannons, (a, b) -> {
            if (a.x == b.x) return a.y - b.y;
            else return a.x - b.x;
        });
        i = 0;
        while (i < n) {
            int j = i;
            while (j < n && cannons[j].x == cannons[i].x) {
                j++;
            }
            for (int k = i; k < j; k++) {
                if (k - 2 >= i) ans[cannons[k].id]++;
                if (k + 2 < j) ans[cannons[k].id]++;
            }
            i = j;
        }
        for (int k = 0; k < n; k++) {
            bw.write(String.valueOf(ans[k]) + "\n");
        }
        br.close();
        bw.close();
    }
}
