import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class Permutations {

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        solve(in);
    }

    static void solve(FastReader in) throws IOException {
        int n = in.nextInt();

        if (n == 1) {
            System.out.println(1);
            return;
        }

        if (n <= 3) {
            System.out.println("NO SOLUTION");
            return;
        }

        StringBuilder result = new StringBuilder();

        // Even numbers
        for (int i = 2; i <= n; i += 2) {
            result.append(i).append(" ");
        }

        // Odd numbers
        for (int i = 1; i <= n; i += 2) {
            result.append(i).append(" ");
        }

        System.out.println(result);
    }
}