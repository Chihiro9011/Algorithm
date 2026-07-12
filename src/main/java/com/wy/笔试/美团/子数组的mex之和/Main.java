package com.wy.笔试.美团.子数组的mex之和;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        int[] nums = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }
        long mexSum = 0;
        //代表012最后一次出现的位置
        int last0 = -1, last1 = -1, last2 = -1;
        for (int right = 0; right < n; right++) {
            if (nums[right] == 0) last0 = right;
            else if (nums[right] == 1) last1 = right;
            else if (nums[right] == 2) last2 = right;
            mexSum += last0 + 1;
            mexSum += Math.min(last0, last1) + 1;
            mexSum += Math.min(Math.min(last0, last1), last2) + 1;
        }
        bw.write(String.valueOf(mexSum));
        br.close();
        bw.close();
    }
}
