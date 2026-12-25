import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n, answer;
    static int[][] stickers, dp;

    static void input() throws IOException {
        n = Integer.parseInt(br.readLine());
        stickers = new int[2][n + 2];
        dp = new int[2][n + 2];
        for (int i = 0; i < 2; ++i) {
            st = new StringTokenizer(br.readLine());
            for(int j = 2; j <= n + 1; ++j) {
                stickers[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        answer = 0;
    }

    static void solution() {
        for(int j = 2; j <= n + 1; ++j) {
            for (int i = 0; i < 2; ++i) {
                dp[i][j] = Math.max(Math.max(dp[1 - i][j - 1], dp[i][j - 2]), dp[1 - i][j - 2]) + stickers[i][j];
            }
        }
        System.out.println(Math.max(dp[0][n + 1], dp[1][n + 1]));
    }

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
        for(int i = 0; i < t; ++i) {
            input();
            solution();
        }
    }
}