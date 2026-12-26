import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static int answer;
    static String s;
    static int[] count;

    static void input() throws IOException {
        s = br.readLine();
        count = new int[26];
        for (char c : s.toCharArray()) {
            ++count[c - 'a'];
        }
        answer = 0;
    }

    static void rec(int index, char prev) {
        if (index == s.length()) {
            ++answer;
            return;
        }
        for (int i = 0; i < 26; ++i) {
            if(count[i] == 0 || prev == ('a' + i)) continue;
            --count[i];
            rec(index + 1, (char)('a' + i));
            ++count[i];
        }
    }

    static void solution() {
        for (int i = 0; i < 26; ++i) {
            if(count[i] == 0) continue;
            --count[i];
            rec(1, (char)('a' + i));
            ++count[i];
        }
        System.out.println(answer);
    }

    public static void main(String[] args) throws IOException {
        input();
        solution();
    }
}