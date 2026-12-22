import java.util.*;
import java.io.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n, k;
    static int[] a, term;

    static void input() throws IOException {
        n = Integer.parseInt(br.readLine());
        k = Integer.parseInt(br.readLine());
        a = new int[n];
        term = new int[n - 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; ++i) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(a);
        for (int i = 1; i < n; ++i) {
            term[i - 1] = a[i] - a[i - 1];
        }
    }

    static void solution() {
        Arrays.sort(term);
        int answer = 0;
        for (int i = 0; i < n - k; ++i) {
            answer += term[i];
        }
        System.out.println(answer);
    }

    public static void main(String[] args) throws IOException {
        input();
        solution();
    }
}