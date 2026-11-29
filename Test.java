// There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai.

// For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.
// Return the ordering of courses you should take to finish all courses. If there are many valid answers, return any of them. If it is impossible to finish all courses, return an empty array.
// numCourses = 2, prerequisites = [[1,0]]
// numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
// list -> 0-> 1 and 1 -> 0 

// indegree array = 1 , 1 

// queue  arrayList = 0 size!= 2 


// 1-> 2  and 2-> 3 and 3-> 4 and 4-> 2

//  indegree = 0 , 1 , 1 , 1 



import java.util.*;
class Test{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int numCourses = sc.nextInt();

        int n = sc.nextInt();
        
        List<int []> prerequisties  = new ArrayList<>();

        for(int i=0;i<n;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            prerequisties.add(new int []{u,v});
        }


        List<List<Integer>>  graph = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }

        int indegree[] = new int [numCourses];

        for(int i=0;i<prerequisties.size();i++){
            int u = prerequisties.get(i)[0];
            int v = prerequisties.get(i)[1];

            graph.get(u).add(v);

            indegree[v] = indegree[v] + 1;
        }


        Queue<Integer> q = new LinkedList<>();

        List<Integer> result = new ArrayList<>();

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.offer(i);
                result.add(i);
            }
        }

        

        while(!q.isEmpty()){
            int curr = q.poll();

            for(int neighbour : graph.get(curr)){
                indegree[neighbour]--;

                if(indegree[neighbour]==0){
                    q.offer(neighbour);
                    result.add(neighbour);
                }
            }
        }

        if(result.size() == numCourses){
            for(int i=0;i<result.size();i++){
                System.out.print(result.get(i) + " ");
            }
        }
        else{
            System.out.println("Invalid");
        }


    }
}

