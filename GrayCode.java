import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class GrayCode {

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
        solve(in);
    }

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    static void solve(FastReader in) throws IOException {
        // write your logic here
        int n = in.nextInt();

        StringBuilder ans = new StringBuilder();

        int limit = (1<<n);

        for(int i=0;i<limit;i++){
            int num = i ^ (i>>1);
            String s = Integer.toBinaryString(num);
            while(s.length() < n){
                s = "0" + s;
            }
            ans.append(s).append("\n");
        }

        System.out.println(ans);
    }
}