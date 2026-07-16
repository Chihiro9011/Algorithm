import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] a = new int[n + 1];
        long total = 0;
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
            total += a[i];
        }

        if (n > 2 * m)  {
            bw.write("-1");
            br.close();
            bw.close();
            return;
        }

        if (n < m) {
            bw.write(String.valueOf(total * 1.0));
            br.close();
            bw.close();
            return;
        }

        // 需要双页操作的次数
        int opCnt = n - m;
        // dp的含义是在前i页使用j次双页操作的最小损失
        long[][] dp = new long[n + 1][opCnt + 1];
        // 初始化，0x3f3f3f3f代表操作不合法
        for (long[] row : dp) {
            Arrays.fill(row, 0x3f3f3f3f);
        }
        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= opCnt; j++) {
                if (dp[i - 1][j] < 0x3f3f3f3f)
                    dp[i][j] = dp[i - 1][j];
                if (i >= 2 && j >= 1 && dp[i - 2][j - 1] < 0x3f3f3f3f)
                    dp[i][j] = Math.min(dp[i][j], dp[i - 2][j - 1] + (a[i - 1] + a[i]));
            }
        }
        bw.write(String.valueOf(total - dp[n][opCnt] / 2.0));
        br.close();
        bw.close();
    }
}