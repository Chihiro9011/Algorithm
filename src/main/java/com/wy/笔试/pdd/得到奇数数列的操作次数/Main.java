import java.util.*;
import java.io.*;

public class Main {
    private static int getCnt(long num) {
        int cnt = 0;
        while (num % 2 == 0) {
            num = num / 2;
            cnt++;
        }
        return cnt;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int testNum = Integer.parseInt(st1.nextToken());
        for (int t = 0; t < testNum; t++) {
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st2.nextToken());
            long[] nums = new long[n];
            StringTokenizer st3 = new StringTokenizer(br.readLine());
            boolean hasOdd = false;
            int evenNum = 0;
            int minV2 = Integer.MAX_VALUE;  // 比如 8 / 12，12 变为奇数只需要两次，但 8 需要三次
            for (int i = 0; i < n; i++) {
                nums[i] = Long.parseLong(st3.nextToken());
                if (nums[i] % 2 == 1) {
                    hasOdd = true;
                } else {
                    evenNum++;
                    minV2 = Math.min(minV2, getCnt(nums[i]));
                }

            }
            if (evenNum == 0) {
                bw.write(String.valueOf(0) + "\n");
            } else if (hasOdd) {
                bw.write(String.valueOf(evenNum) + "\n");
            } else {
                bw.write(String.valueOf(minV2 + evenNum - 1) + "\n");
            }
        }
        br.close();
        bw.close();
    }
}