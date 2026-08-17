import java.util.*;

class Solution {
    public boolean[] visited;
    public boolean[] instack;

    public boolean DFS(ArrayList<ArrayList<Integer>> adj, int parent, int node) {
        visited[node] = true;
        instack[node] = true; // extra from undirected
        for (int i = 0; i < adj.get(node).size(); i++) {
            if (visited[adj.get(node).get(i)]) {
                if (instack[adj.get(node).get(i)]) { // different condition than undirected
                    return true;
                }
            } else {
                if (DFS(adj, node, adj.get(node).get(i)) == true) {
                    return true;
                }
            }
        }
        instack[node] = false; // remove elements from stack - extra
        return false;
    }

    public boolean isCyclic(int V, int[][] edges) {
        // code here
        int v = V;
        visited = new boolean[v];
        instack = new boolean[v];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        int m = edges.length;
        for (int i = 0; i < m; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
        }
        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                if (DFS(adj, -1, i)) {
                    return true;
                }
            }
        }

        return false;

    }
}