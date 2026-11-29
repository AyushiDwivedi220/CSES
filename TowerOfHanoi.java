import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class TowerOfHanoi {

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
        int moves = helper('1', '2', '3',n,ans);

        System.out.println(moves);
        System.out.println(ans);


    }

    public static int helper(char a , char b , char c, int n,StringBuilder ans){
        if(n==0) return 0;

        if(n==1) {
            ans.append(a).append(" ").append(c).append('\n');
            return 1;
        }

        
        int disksFromAtoB = helper(a,c,b,n-1 , ans);
        ans.append(a).append(" ").append(c).append('\n');
        int diskFromBtoC = helper(b,a,c,n-1,ans);
        return disksFromAtoB + 1 + diskFromBtoC;
    }
}