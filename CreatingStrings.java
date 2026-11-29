import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class CreatingStrings {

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
        String s = in.next();

        TreeSet<String> set = new TreeSet<>();

        StringBuilder sb = new StringBuilder(s);

        helper(0,s,set,sb);

        System.out.println(set.size());

        StringBuilder ans = new StringBuilder();

        for(String str : set){
            ans.append(str).append('\n');
        }

        System.out.println(ans.toString());
    }

    static void helper(int i, String s , TreeSet<String> set,StringBuilder sb){
        if(i==s.length()){
            set.add(sb.toString());
            return;
        }

        for(int j=i;j<sb.length();j++){
            
            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);

            helper(i+1,s,set,sb);
            
            temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j,temp);
        }
    }
}