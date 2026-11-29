import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class CountingRooms {

    static int dir [][] = {{1,0},{-1,0},{0,1},{0,-1}};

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
        char nextChar() throws IOException {return next().charAt(0);}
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
        int m = in.nextInt();


        char grid [][] = new char [n][m];

        for(int i=0;i<n;i++){
            grid[i] = in.next().toCharArray();
        }

        int count = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='.'){
                    count++;
                    bfs(i,j,grid);
                }
            }
        }


        System.out.println(count);


    }

    public static void bfs(int row, int col, char grid [][]){
        Queue<int []> q = new LinkedList<>();

        q.offer(new int []{row,col});

        grid[row][col]='#';

        while(!q.isEmpty()){
            int curr[] = q.poll();
            int currrow = curr[0];
            int currcol = curr[1];

            for(int i=0;i<4;i++){
                int nr = currrow + dir[i][0];
                int nc = currcol + dir[i][1];

                if(nr<grid.length && nr>=0 && nc<grid[0].length && nc>=0 && grid[nr][nc]=='.'){
                    q.offer(new int []{nr,nc});
                    grid[nr][nc]='#';
                }
            }
        }
    }
}