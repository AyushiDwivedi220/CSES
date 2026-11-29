import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class CoinPiles {

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException { return Integer.parseInt(next()); }
        long nextLong() throws IOException { return Long.parseLong(next()); }
        String nextLine() throws IOException { return br.readLine(); }
    }

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        int t = in.nextInt();
        while (t-- > 0) solve(in);
    }

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    static void solve(FastReader in) throws IOException {
        // write your logic here

        long a = in.nextLong();
    long b = in.nextLong();

    if ((a + b) % 3 == 0 && Math.max(a, b) <= 2 * Math.min(a, b)) {
        System.out.println("YES");
    } else {
        System.out.println("NO");
    }
        
    }
}