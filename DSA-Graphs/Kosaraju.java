import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Kosaraju {
    class Solution {

        public void DFS(int i, boolean[] visited, List<List<Integer>> adj, Stack<Integer> st) {
            visited[i] = true;
            for (int j = 0; j < adj.get(i).size(); j++) {
                if (!visited[adj.get(i).get(j)]) {

                    DFS(adj.get(i).get(j), visited, adj, st);
                }
            }
            st.push(i);

        }

        public void DFS2(int node, boolean[] visited, List<List<Integer>> reverAdj) {
            visited[node] = true;
            for (int i = 0; i < reverAdj.get(node).size(); i++) {
                if (!visited[reverAdj.get(node).get(i)]) {
                    DFS2(reverAdj.get(node).get(i), visited, reverAdj);
                }
            }
        }

        // Function to find number of strongly connected components in the graph
        public int kosaraju(int V, int[][] edges) {
            // code here
            boolean[] visited = new boolean[V];
            Stack<Integer> st = new Stack();

            // create adj list
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
            for (int i = 0; i < edges.length; i++) {
                int node = edges[i][0];
                int neib = edges[i][1];
                adj.get(node).add(neib);
            }

            // find elements and push to stack
            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    DFS(i, visited, adj, st);
                }
            }

            // reverse the graph
            List<List<Integer>> reverAdj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                reverAdj.add(new ArrayList<>());
            }

            for (int i = 0; i < edges.length; i++) {
                int node = edges[i][1];
                int neib = edges[i][0];
                reverAdj.get(node).add(neib);
            }

            Arrays.fill(visited, false);

            int scc = 0;
            while (!st.isEmpty()) {
                int node = st.pop();
                if (!visited[node]) {
                    DFS2(node, visited, reverAdj);
                    scc++;
                }

            }

            return scc;

        }
    }
}
