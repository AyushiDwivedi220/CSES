
import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class Monsters {

    static int dir[][] = {
        {1,0}, {-1,0}, {0,1}, {0,-1}
    };

    // D, U, R, L
    static char symbol[] = {'D', 'U', 'R', 'L'};

    static class FastReader {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st;

        String next() throws IOException {
            while(st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        String nextLine() throws IOException {
            return br.readLine();
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        solve(in);
    }

    static void solve(FastReader in) throws IOException {

        int n = in.nextInt();
        int m = in.nextInt();

        char grid[][] = new char[n][m];

        int sx = -1, sy = -1;

        for(int i = 0; i < n; i++) {

            String curr = in.nextLine();

            for(int j = 0; j < m; j++) {

                grid[i][j] = curr.charAt(j);

                if(grid[i][j] == 'A') {
                    sx = i;
                    sy = j;
                }
            }
        }

        int monstersTime[][] = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(monstersTime[i], Integer.MAX_VALUE);
        }

        // Step 1: Multi-source BFS from monsters
        monsters_bfs(grid, monstersTime);

        // Step 2: Multi-source BFS from boundaries

        int exitTime[][] = new int[n][m];
        char parent[][] = new char[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(exitTime[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        // Add all boundary floor cells
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(i == 0 || j == 0 || i == n-1 || j == m-1) {

                    if(grid[i][j] == '.' &&
                       monstersTime[i][j] > 0) {

                        q.offer(new int[]{i, j});
                        exitTime[i][j] = 0;
                    }
                }
            }
        }

        // Boundary BFS
        while(!q.isEmpty()) {

            int curr[] = q.poll();

            int r = curr[0];
            int c = curr[1];

            // Reached A
            if(r == sx && c == sy) {
                break;
            }

            for(int d = 0; d < 4; d++) {

                int nr = r + dir[d][0];
                int nc = c + dir[d][1];

                if(nr < 0 || nr >= n ||
                   nc < 0 || nc >= m)
                    continue;

                if(grid[nr][nc] == '#')
                    continue;

                if(exitTime[nr][nc] != -1)
                    continue;

                int newTime = exitTime[r][c] + 1;

                // Must reach this cell before monsters
                if(newTime >= monstersTime[nr][nc])
                    continue;

                exitTime[nr][nc] = newTime;

                // Direction from parent to current cell
                parent[nr][nc] = symbol[d ^ 1];

                q.offer(new int[]{nr, nc});
            }
        }

        // Step 3: Check whether A was reached
        if(exitTime[sx][sy] == -1) {
            System.out.println("NO");
            return;
        }

        // Step 4: Reconstruct path from A to boundary
        StringBuilder path = new StringBuilder();

        int r = sx, c = sy;

        while(exitTime[r][c] != 0) {

            char move = parent[r][c];

            path.append(move);

            // Move backwards towards the boundary
            if(move == 'D') r--;
            else if(move == 'U') r++;
            else if(move == 'R') c--;
            else if(move == 'L') c++;
        }

        // Reverse because we reconstructed boundary -> A
        path.reverse();

        System.out.println("YES");
        System.out.println(path.length());
        System.out.println(path);
    }

    // Multi-source BFS from all monsters
    static void monsters_bfs(char grid[][], int monstersTime[][]) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid[i][j] == 'M') {

                    q.offer(new int[]{i, j});
                    monstersTime[i][j] = 0;
                }
            }
        }

        while(!q.isEmpty()) {

            int curr[] = q.poll();

            int r = curr[0];
            int c = curr[1];

            for(int d = 0; d < 4; d++) {

                int nr = r + dir[d][0];
                int nc = c + dir[d][1];

                if(nr < 0 || nr >= n ||
                   nc < 0 || nc >= m)
                    continue;

                if(grid[nr][nc] == '#')
                    continue;

                if(monstersTime[nr][nc] != Integer.MAX_VALUE)
                    continue;

                monstersTime[nr][nc] =
                    monstersTime[r][c] + 1;

                q.offer(new int[]{nr, nc});
            }
        }
    }
}
