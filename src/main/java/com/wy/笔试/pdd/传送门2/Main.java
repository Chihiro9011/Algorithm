package com.wy.笔试.pdd.传送门2;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int[] nums = new int[n];
        long[] sums = new long[n + 1];
        long[] peak = new long[n + 1];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            nums[i - 1] = Integer.parseInt(st2.nextToken());
            sums[i] = sums[i - 1] + nums[i - 1];
            peak[i] = Math.max(peak[i - 1], Math.abs(sums[i]));
        }
        long[] maxSums = new long[n + 1], minSums = new long[n + 1];
        maxSums[n] = minSums[n] = sums[n];
        for (int i = n - 1; i >= 0; i--) {
            maxSums[i] = Math.max(maxSums[i + 1], sums[i]);
            minSums[i] = Math.min(minSums[i + 1], sums[i]);
        }
        long res = 0;
        for (int i = 0; i <= n; i++) {
            res = Math.max(res,
                    Math.max(peak[i],
                            Math.max(maxSums[i] - 2 * sums[i], 2 * sums[i] - minSums[i])));
        }
        bw.write(String.valueOf(res));
        br.close();
        bw.close();
    }
}