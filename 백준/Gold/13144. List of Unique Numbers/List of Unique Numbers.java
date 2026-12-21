import java.util.*;
import java.io.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n;
    static long answer;
    static int[] a, last;

    static void input() throws IOException {
        n = Integer.parseInt(br.readLine());
        a = new int[n];
        last = new int[100001];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; ++i) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        answer = 0;
        Arrays.fill(last, -1);
    }

    static void solution() {
        int l = 0;
        for (int r = 0; r < n; ++r) {
            l = Math.max(l, last[a[r]] + 1);
            answer += (r - l + 1);
            last[a[r]] = r;
        }
        System.out.println(answer);
    }

    public static void main(String[] args) throws IOException {
        input();
        solution();
    }
}