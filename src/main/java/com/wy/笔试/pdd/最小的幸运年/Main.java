package com.wy.笔试.pdd.最小的幸运年;

import java.util.*;
import java.io.*;

public class Main {
    private static boolean isLucky(int num) {
        char[] numChar = String.valueOf(num).toCharArray();
        int[] stat = new int[10];
        boolean flag = true;
        for (char ch : numChar) {
            stat[ch - '0']++;
            if (stat[ch - '0'] > 1) {
                flag = false;
                break;
            }
        }
        return flag;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer stt = new StringTokenizer(br.readLine());
        int testGroupNum = Integer.parseInt(stt.nextToken());
        for (int i = 0; i < testGroupNum; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            for (int end = start + 1; ; end++) {
                if (isLucky(end)) {
                    bw.write(String.valueOf(end) + "\n");
                    break;
                };
            }
        }
        br.close();
        bw.close();
    }
}
