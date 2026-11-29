import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;

public class BuildingRoads{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int component = 0;

        List<Integer> locations = new ArrayList<>();

        int visited [] = new int [n+1];

        for(int i=1;i<=n;i++){
            if(visited[i]==0){
                component++;
                locations.add(i);
                bfs(i,visited,graph);
            }
        }

        bw.write(String.valueOf(component - 1));
        bw.write("\n");

        for(int i=1;i<locations.size();i++){
            bw.write(locations.get(i-1) + " " + locations.get(i));
            bw.write("\n");
        }

        bw.flush();

    }

    public static void bfs(int src, int visited[], List<List<Integer>> graph){
        visited[src] = 1;

        Queue<Integer> q = new LinkedList<>();
        q.offer(src);

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int child : graph.get(curr)){
                if(visited[child]==0){
                    q.offer(child);
                    visited[child] = 1;
                }
            }
        }
    }
}