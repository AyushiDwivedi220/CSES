import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class AppleDivision {
    static long minimum;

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
        int n = in.nextInt();

        int nums[] = new int [n];
        long totalSum = 0;

        for(int i=0;i<n;i++){
            nums[i] = in.nextInt();
            totalSum+=nums[i];
        }

        minimum = Integer.MAX_VALUE;

        helper(0,0,nums,totalSum);

        System.out.println(minimum);
    }

    static void helper(long sum , int i, int nums[], long totalSum){
        if(i==nums.length){
            minimum = Math.min(minimum,Math.abs(sum - (totalSum-sum)));
            return;
        }
        helper(sum+nums[i],i+1,nums,totalSum);
        helper(sum,i+1,nums,totalSum);

    }
}