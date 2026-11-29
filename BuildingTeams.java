import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class BuildingTeams {
    static boolean possible;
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
        possible = true;

        int n = in.nextInt();
        int m = in.nextInt();

        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            int u = in.nextInt();
            int v = in.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int color [] = new int [n+1];
        Arrays.fill(color,-1);

        for(int i=1;i<=n;i++){
            if(color[i]==-1){
                bfs(i,color,graph);

                if(!possible) return;
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i=1;i<color.length;i++){
            sb.append(color[i]).append(' ');
        }

        if(possible){
            System.out.println(sb.toString());
        }
    }

    public static void bfs(int src, int color[],List<List<Integer>> graph){
        Queue<Integer> q = new LinkedList<>();

        q.offer(src);
        color[src]=1;
        

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int child:graph.get(curr)){
                if(color[child]==-1){
                    q.offer(child);
                    if(color[curr]==1){
                        color[child]=2;
                    }
                    else{
                        color[child]=1;
                    }
                }
                else if(color[child]!=-1 && color[child]==color[curr]){
                    System.out.println("IMPOSSIBLE");
                    possible = false;
                    return;
                }
            }
        }
    }
}