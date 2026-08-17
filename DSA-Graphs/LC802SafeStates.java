import java.util.ArrayList;
import java.util.List;

public class LC802SafeStates {
    class Solution {
        public boolean[] visited;
        public boolean[] inPath;
        public boolean[] isSafe;

        public boolean DFS(int node, int[][] graph) {
            visited[node] = true;
            inPath[node] = true;
            for (int i = 0; i < graph[node].length; i++) {
                if (!visited[graph[node][i]]) {
                    if (DFS(graph[node][i], graph) == true) {
                        return true;
                    }
                }
                if (inPath[graph[node][i]] == true) {
                    return true;
                }
            }
            inPath[node] = false;
            isSafe[node] = true;
            return false;
        }

        public List<Integer> eventualSafeNodes(int[][] graph) {
            int n = graph.length;
            visited = new boolean[n];
            inPath = new boolean[n];
            isSafe = new boolean[n];
            ArrayList<Integer> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                DFS(i, graph);
            }
            for (int i = 0; i < n; i++) {
                if (isSafe[i] == true) {
                    list.add(i);
                }
            }
            return list;
        }
    }
}
