import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        int testNum = Integer.parseInt(st1.nextToken());
        for (int t = 0; t < testNum; t++) {
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st2.nextToken());
            int[] val = new int[n];
            StringTokenizer st3 = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                val[i] = Integer.parseInt(st3.nextToken());
            }
            List<int[]> tree = new ArrayList<>(n - 1);
            int sum = 0;
            for (int i = 0; i < n - 1; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                tree.add(new int[] {u, v, w});
                sum += w;
            }
            tree.sort((o1, o2) -> o1[2] - o2[2]);
            int res = sum + val[0];
            for (int i = 0; i < n - 1; i++) {
                sum -= tree.get(i)[2];
                res = Math.max(res, sum + val[i + 1]);
            }
            bw.write(String.valueOf(res) + "\n");
        }
        br.close();
        bw.close();
    }
}