package com.wy.笔试.pdd.变成单峰序列的最少次数;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st1.nextToken());
        long[] nums = new long[n];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            nums[i] = Long.parseLong(st2.nextToken());
        }
        // 以下是处理逻辑，分别计算左边单调增 + 右边单调减
        long[] left = new long[n], right = new long[n];
        long[] opCntLeft = new long[n], opCntRight = new long[n];
        left[0] = nums[0];
        for (int i = 1; i < n; i++) {
            left[i] = Math.max(left[i - 1] + 1, nums[i]);
            opCntLeft[i] = opCntLeft[i - 1] + left[i] - nums[i];

        }
        right[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1] + 1, nums[i]);
            opCntRight[i] = opCntRight[i + 1] + right[i] - nums[i];
        }
        long res = Long.MAX_VALUE;
        for (int i = 1; i < n - 1; i++) {
            long opCnt = opCntLeft[i - 1] + opCntRight[i + 1];
            opCnt += Math.max(left[i], right[i]) - nums[i];
            res = Math.min(opCnt, res);
        }
        bw.write(String.valueOf(res));
        br.close();
        bw.close();
    }
}