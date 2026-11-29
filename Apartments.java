import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class Apartments {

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
        int k = in.nextInt();

        int applicants [] = new int [n];

        for(int i=0;i<n;i++){
            int greed = in.nextInt();
            applicants[i] = greed;
        }

        int apartments [] = new int [m];

        for(int i=0;i<m;i++){
            int size = in.nextInt();
            apartments[i] = size;

        }

        Arrays.sort(apartments);
        Arrays.sort(applicants);

        int i = 0;
        int j = 0;
        int count = 0;

        while(i<n && j<m){
            if(Math.abs(applicants[i] - apartments[j])<=k){
                i++;
                j++;
                count++;
            }
            else if(applicants[i]>apartments[j]){
                j++;
            }
            else{
                i++;
            }
        }

        System.out.println(count);

    }
}