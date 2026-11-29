import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class SumOfTwoValues {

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
        int target = in.nextInt();

        int nums [] = new int [n];

        for(int i=0;i<n;i++){
            nums[i] = in.nextInt();
        }

        int ans []  = new int [2];
        boolean found = false;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int num = nums[i];

            if(map.containsKey(target - num)){
                ans[0] = i+1;
                ans[1] = map.get(target - num);
                found = true;
            }
            map.put(num,i+1);
        }

        if(!found){
            System.out.println("IMPOSSIBLE");
            return;
        }

        System.out.println(ans[1] + " " + ans[0]);

    }
}