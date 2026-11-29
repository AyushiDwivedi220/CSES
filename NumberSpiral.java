import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class NumberSpiral {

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
        long y = in.nextLong();
        long x = in.nextLong();
        
        long n = Math.max(x,y);

        long ans = -1;
        if(y>x){
            if(y%2==0){
                ans = y*y-x+1;
            }
            else{
                ans = (y-1) * (y-1) + x;
            }
        }
        else{
            if(x%2==1){
                ans = x*x-y+1;
            }
            else{
                ans = (x-1) * (x-1) + y;
            }
        }

        System.out.println(ans);
    }
}