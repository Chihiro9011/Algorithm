package com.wy.笔试.美团.小美的文本加密;

import java.io.*;

public class Main {
    private static void reverse(char[] s, int i, int j) {
        while (i < j) {
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
    }
    private static void moveLeft(char[] s, int p) {
        int cnt = p % s.length;
        reverse(s, 0, s.length - 1);
        reverse(s, 0, s.length - cnt - 1);
        reverse(s, s.length - cnt, s.length - 1);
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int testCnt = Integer.parseInt(br.readLine());
        while (testCnt-- > 0) {
            int p = 0;
            StringBuilder decoder = new StringBuilder();
            char[] encoder = br.readLine().toCharArray();
            for (char ch : encoder) {
                if (ch >= '0' && ch <= '9') {
                    if (p == 0) p = ch - '0';
                    else p = 10 * p + ch - '0';
                } else {
                    if (p != 0 && !decoder.isEmpty()) {
                        char[] tmp1 = decoder.toString().toCharArray();
                        moveLeft(tmp1, p);
                        decoder = new StringBuilder(new String(tmp1));
                    }
                    p = 0;
                    if (ch == 'R') {
                        if (!decoder.isEmpty()) {
                            char[] tmp2 = decoder.toString().toCharArray();
                            reverse(tmp2, 0, tmp2.length - 1);
                            decoder = new StringBuilder(new String(tmp2));
                        }
                    } else {
                        decoder.append(ch);
                    }
                }
            }
            bw.write(decoder.toString() + "\n");
        }
        br.close();
        bw.close();
    }
}