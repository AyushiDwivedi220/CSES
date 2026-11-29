import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class FerrisWheel {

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
        int m = in.nextInt();

        int weights [] = new int [n];

        for(int i=0;i<n;i++){
            int weight = in.nextInt();
            weights[i] = weight;
        }

        Arrays.sort(weights);

        int i=0;
        int j= n-1;
        int count = 0;

        while(i<j){
            int child_one = weights[i];
            int child_two = weights[j];

            if(child_one + child_two <= m){
                i++;
                j--;
                count++;
            }
            else{
                j--;
                count++;
            }
        }

        if(j-i+1 == 1) count++;
        System.out.println(count);
    }
}