import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.*;

public class MessageRoute{
    public static void main(String [] args)throws IOException{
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

        int visited[] = new int [n+1];

        int parent[] = new int [n+1];
        Arrays.fill(parent,-1);

        bfs(1,visited,graph,parent);

        if(visited[n]==0){
            bw.write("IMPOSSIBLE");
        }
        else{
            int count = 0;
            int curr = n;
            List<Integer> result = new ArrayList<>();

            while(curr!=-1){
                result.add(curr);
                curr = parent[curr];
                count++;
            }

            bw.write(String.valueOf(count));
            bw.write("\n");
            Collections.reverse(result);
            for(int num:result){
                bw.write(String.valueOf(num));
                bw.write(" ");
            }
        }

        bw.flush();
        
    }

    public static void bfs(int src, int visited[], List<List<Integer>> graph,int parent[]){
        visited[src]=1;

        Queue<Integer> q = new LinkedList<>();
        q.offer(src);

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int child:graph.get(curr)){
                if(visited[child]==0){
                    visited[child]=1;
                    q.offer(child);
                    parent[child] = curr;
                }
            }
        }
    }
}