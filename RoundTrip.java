
import java.io.*;
import java.util.*;

// Ayushi Dwivedi
public class RoundTrip {

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    static List<Integer> cycle = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        solve(in);
    }

    static void solve(FastReader in) throws IOException {

        int n = in.nextInt();
        int m = in.nextInt();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        int[] visited = new int[n + 1];
        int[] parent = new int[n + 1];

        Arrays.fill(parent, -1);

        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for (int i = 1; i <= n; i++) {

            if (visited[i] == 0) {

                if (dfs(i, -1, visited, parent, graph)) {

                    System.out.println(cycle.size());

                    StringBuilder sb = new StringBuilder();

                    for (int node : cycle) {
                        sb.append(node).append(" ");
                    }

                    System.out.println(sb);
                    return;
                }
            }
        }

        System.out.println("IMPOSSIBLE");
    }

    static boolean dfs(
            int curr,
            int par,
            int[] visited,
            int[] parent,
            List<List<Integer>> graph) {

        visited[curr] = 1;

        for (int child : graph.get(curr)) {

            if (child == par) {
                continue;
            }

            if (visited[child] == 0) {

                parent[child] = curr;

                if (dfs(child, curr, visited, parent, graph)) {
                    return true;
                }

            } else if (visited[child] == 1) {

                // Cycle detected

                cycle.add(child);

                int node = curr;

                while (node != child) {
                    cycle.add(node);
                    node = parent[node];
                }

                cycle.add(child);

                Collections.reverse(cycle);

                return true;
            }
        }

        visited[curr] = 2;
        return false;
    }
}
