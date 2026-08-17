import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC1192CriticalConnections {
    class Solution {

        int time = 0;
        List<List<Integer>> bridgec;

        public void DFS(int node, int par, List<List<Integer>> adj,
                boolean[] visited, int[] intime, int[] lowestt) {
            visited[node] = true;
            lowestt[node] = time;
            intime[node] = time;
            time++;
            for (int i = 0; i < adj.get(node).size(); i++) {
                int neib = adj.get(node).get(i);
                if (neib == par) {
                    continue;
                }
                if (!visited[neib]) {
                    DFS(neib, node, adj, visited, intime, lowestt);
                    // before backtracking update the lowtime of parent
                    // and check bridge
                    lowestt[node] = Math.min(lowestt[node], lowestt[neib]);
                    // checking bridge
                    if (lowestt[neib] > intime[node]) {
                        ArrayList<Integer> list = new ArrayList<>();
                        list.add(neib);
                        list.add(node);
                        bridgec.add(list);
                    }
                } else {
                    lowestt[node] = Math.min(intime[neib], lowestt[node]);
                }
            }

        }

        public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
            bridgec = new ArrayList<>();
            // create adjacency list
            List<List<Integer>> adj = new ArrayList<>();
            // fill adjacency list
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }
            for (int i = 0; i < connections.size(); i++) {
                int u = connections.get(i).get(0);
                int v = connections.get(i).get(1);
                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            // create currenttime , lowest time , parent and visited array

            boolean[] visited = new boolean[n];
            int[] intime = new int[n];
            int[] lowestt = new int[n];
            Arrays.fill(intime, -1);
            Arrays.fill(lowestt, -1);

            // running dfs
            for (int i = 0; i < n; i++) {
                if (!visited[i]) {
                    DFS(i, -1, adj, visited, intime, lowestt);
                }
            }

            return bridgec;

        }
    }
}
