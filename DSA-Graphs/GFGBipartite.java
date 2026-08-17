import java.util.ArrayList;
import java.util.Arrays;

public class GFGBipartite {
    class Solution {
        public int[] colored;

        public boolean DFS(ArrayList<ArrayList<Integer>> adj, int currnode, int color) {
            colored[currnode] = color;
            for (int i = 0; i < adj.get(currnode).size(); i++) {
                if (colored[adj.get(currnode).get(i)] == -1) {
                    if (DFS(adj, adj.get(currnode).get(i), 1 - color) == false) {
                        return false;
                    }
                } else if (colored[adj.get(currnode).get(i)] != -1) {
                    if (colored[adj.get(currnode).get(i)] == colored[currnode]) {
                        return false;
                    }
                }

            }
            return true;

        }

        public boolean isBipartite(int V, int[][] edges) {
            // Code here
            int v = V;
            int n = edges.length;
            colored = new int[v];
            Arrays.fill(colored, -1);
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < v; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < n; i++) {
                adj.get(edges[i][0]).add(edges[i][1]);
                adj.get(edges[i][1]).add(edges[i][0]);
            }

            for (int i = 0; i < v; i++) {
                if (colored[i] == -1) {
                    if (DFS(adj, i, 1) == false) {
                        return false;
                    }
                }
            }
            return true;

        }
    }
}
