/*class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        boolean[] vis=new boolean[n];
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int u=edges[i][1];
            adj[u].add(v)
            adj[v].add(u);
        }
        Queue<Integer> q=new LinkedList<>();
        
    }
}*/
import java.util.*;

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if (source == destination) return true;

        // 1. Build the undirected adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        // 2. Standard BFS setup
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        
        queue.offer(source);
        visited[source] = true;

        // 3. Traverse the graph
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == destination) {
                return true;
            }

            for (int neighbor : graph.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        return false;
    }
}
