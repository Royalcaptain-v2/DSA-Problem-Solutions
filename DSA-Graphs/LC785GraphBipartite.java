/**
 * LC785GraphBipartite
 */
public class LC785GraphBipartite {

    class Solution {
        public boolean DFS(int[][] graph, int[] colored, int currColor, int node) {
            colored[node] = currColor;
            for (int neib : graph[node]) {
                if (colored[neib] != -1) {
                    if (colored[neib] == currColor) {
                        return false;
                    }
                } else {
                    if (DFS(graph, colored, 1 - currColor, neib) == false) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean isBipartite(int[][] graph) {
            int[] colored = new int[graph.length];
            Arrays.fill(colored, -1);
            for (int i = 0; i < graph.length; i++) {
                if (colored[i] == -1) {
                    if (DFS(graph, colored, 1, i) == false) {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}