import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class SubarraySumsIi {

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
        long target = in.nextInt();

        int arr [] = new int [n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }

        HashMap<Long,Long> map = new HashMap<>();

        long prefixSum = 0;

        long count = 0;

        map.put(0L,1L);

        for(int num:arr){
            prefixSum+= num;

            if(map.containsKey(prefixSum-target)){
                count+=map.get(prefixSum-target);
            }

            map.put(prefixSum,map.getOrDefault(prefixSum, 0L)+1);
        }

        System.out.println(count);
    }
}