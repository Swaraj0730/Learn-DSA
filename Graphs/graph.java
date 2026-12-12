package Graphs;

import javax.sound.sampled.Line;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graph {

    static class Edge{
        int src ;
        int dest ;

        Edge(int s, int d){
            this.src = s ;
            this.dest = d ;
        }
    }

    public static void createGraph( ArrayList<Edge>[] graph ){
        for(int i = 0 ; i < graph.length ; i++){
            graph[i] = new ArrayList<Edge>() ;
        }

        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 2));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2,0 ));
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));
    }

    public static void dfs(ArrayList<Edge>  graph[], int curr, boolean[] vis){

        System.out.println(curr);
        vis[curr] = true ;

        for(int i = 0 ; i < graph[curr].size() ; i++){
            Edge e = graph[curr].get(i) ;
            if(!vis[e.dest]){
                dfs(graph, e.dest, vis) ;
            }
        }
    }

    public static void bfs(ArrayList<Edge> graph[], boolean[] vis, int start){

        Queue<Integer> q = new LinkedList<>();
        q.offer(start) ;
        vis[start] = true ;

        while(!q.isEmpty()){

            int curr = q.poll() ;
            System.out.println(curr);

            for(int i = 0 ; i < graph[curr].size() ; i++){
                Edge e = graph[curr].get(i) ;

                if(!vis[e.dest]){
                    q.offer(e.dest) ;
                    vis[e.dest] = true ;
                }

            }
        }
    }
    public static void main() {

        int v = 4 ;
        ArrayList<Edge>[] graph = new ArrayList[4] ;
        createGraph(graph);

        boolean[] vis = new boolean[v] ;
//        for(int i = 0 ; i < v ; i++){
//            if(!vis[i]){
//                dfs(graph, i, vis) ;
//            }
//        }

        for( int i = 0 ; i < v ; i++){
            if(!vis[i]){
                bfs(graph, vis, i);
            }
        }
    }
}
