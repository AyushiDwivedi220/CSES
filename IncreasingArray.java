import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class IncreasingArray {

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
        
        int prev = in.nextInt();
        long cost = 0;

        for(int i=1;i<n;i++){
            int curr = in.nextInt();

            if(curr < prev){
                int diff = prev - curr;
                cost += diff;
                curr = prev;
            }
            prev = curr;
        
            
        }

        System.out.println(cost);
    }
}