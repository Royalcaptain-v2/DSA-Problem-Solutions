import java.util.ArrayList;
import java.util.Stack;

public class TopologicalSortDFS
 {
    class Solution {
        public boolean[] visited;
        Stack<Integer> st;

        public void DFS(int node, ArrayList<ArrayList<Integer>> list) {
            if (!visited[node]) {
                visited[node] = true;
                for (int i = 0; i < list.get(node).size(); i++) {
                    DFS(list.get(node).get(i), list);
                }
                st.push(node);
            }
        }

        public ArrayList<Integer> topoSort(int V, int[][] edges) {
            st = new Stack<>();
            visited = new boolean[V];
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                list.add(new ArrayList<>());
            }

            for (int i = 0; i < edges.length; i++) {
                list.get(edges[i][0]).add(edges[i][1]);
            }
            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    DFS(i, list);
                }
            }

            ArrayList<Integer> res = new ArrayList<>();
            while (!st.isEmpty()) {
                res.add(st.pop());
            }
            return res;
        }
    }
}
