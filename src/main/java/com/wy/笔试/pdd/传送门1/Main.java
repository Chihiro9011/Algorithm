package com.wy.笔试.pdd.传送门1;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st1.nextToken());
        int[] nums = new int[n];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        long negativeSum = 0, positiveSum = 0;
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(st2.nextToken());
            if (nums[i] > 0) positiveSum += nums[i];
            else negativeSum += nums[i];
        }
        bw.write(String.valueOf(- negativeSum + positiveSum));
        br.close();
        bw.close();
    }
}