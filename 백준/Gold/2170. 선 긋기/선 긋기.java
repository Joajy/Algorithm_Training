import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int n, answer;
    static int[][] lines;

    static void input() throws IOException {
        n = Integer.parseInt(br.readLine());
        lines = new int[n][2];
        for (int i = 0; i < n; ++i) {
            st = new StringTokenizer(br.readLine());
            lines[i][0] = Integer.parseInt(st.nextToken());
            lines[i][1] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(lines, (o1, o2) -> {
            if (o1[0] == o2[0]) {
                return Integer.compare(o1[1], o2[1]);
            }
            return Integer.compare(o1[0], o2[0]);
        });
        answer = 0;
    }

    static void solution() {
        int start = lines[0][0];
        int end   = lines[0][1];
        for (int i = 1; i < lines.length; ++i) {
            // 현재 끝보다 새로운 라인의 시작점이 더 멀 경우
            if(end < lines[i][0]) {
                answer += end - start;
                start = lines[i][0];
                end   = lines[i][1];
            } else {
                end = Math.max(end, lines[i][1]);
            }
        }
        answer += (end - start);
        System.out.println(answer);
    }

    public static void main(String[] args) throws IOException {
        input();
        solution();
    }
}