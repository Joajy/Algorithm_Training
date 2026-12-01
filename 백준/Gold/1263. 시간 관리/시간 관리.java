import java.util.*;
import java.io.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int n;
    static int[][] works;

    static void input() throws IOException {
        n = Integer.parseInt(br.readLine());
        works = new int[n][2];
        for (int i = 0; i < n; ++i) {
            st = new StringTokenizer(br.readLine());
            works[i][0] = Integer.parseInt(st.nextToken());
            works[i][1] = Integer.parseInt(st.nextToken());
        }
    }

    static void solution() {
        Arrays.sort(works, (o1, o2) -> {
            return Integer.compare(o2[1], o1[1]);
        });
        int minTime = works[0][1] - works[0][0];
        for (int i = 1; i < n; ++i) {
            minTime = Math.min(minTime, works[i][1]) - works[i][0];
        }
        if(minTime < 0) System.out.println(-1);
        else System.out.println(minTime);
    }

    public static void main(String[] args) throws IOException {
        input();
        solution();
    }
}