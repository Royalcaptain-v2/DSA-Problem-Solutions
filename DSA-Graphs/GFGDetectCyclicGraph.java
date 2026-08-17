import java.util.*;

class GFGDetectCyclicGraph {
    public boolean[] visited;

    public boolean DFS(ArrayList<ArrayList<Integer>> adj, int parent, int node) {
        visited[node] = true;
        for (int i = 0; i < adj.get(node).size(); i++) {
            if (visited[adj.get(node).get(i)]) {
                if (parent != adj.get(node).get(i)) {
                    return true;
                }
            } else {
                if (DFS(adj, node, adj.get(node).get(i)) == true) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCycle(int V, int[][] edges) {
        // Code here
        int v = V;
        visited = new boolean[v];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        int m = edges.length;
        for (int i = 0; i < m; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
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