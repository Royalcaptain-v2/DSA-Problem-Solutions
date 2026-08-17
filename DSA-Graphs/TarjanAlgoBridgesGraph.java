public class TarjanAlgoBridgesGraph {
    class Solution {
        int time = 0;
        List<int[]> bridgec;

        public void DFS(int node, int par, List<List<Integer>> adj,
                boolean[] visited, int[] parent, int[] intime, int[] lowestt) {
            visited[node] = true;
            // parent[node] = par; remove the parent array as parent is already passed to DFS
            lowestt[node] = time;
            intime[node] = time;
            time++;
            for (int i = 0; i < adj.get(node).size(); i++) {
                int neib = adj.get(node).get(i);
                if (neib == par) {
                    continue;
                }
                if (!visited[neib]) {
                    DFS(neib, node, adj, visited, parent, intime, lowestt);
                    // before backtracking update the lowtime of parent
                    // and check bridge
                    lowestt[node] = Math.min(lowestt[node], lowestt[neib]);
                    // checking bridge
                    if (lowestt[neib] > intime[node]) {
                        bridgec.add(new int[] { neib, node });
                    }
                } else {
                    lowestt[node] = Math.min(intime[neib], lowestt[node]);
                }
            }

        }

        public boolean isBridge(int V, int[][] edges, int c, int d) {
            // code here
            bridgec = new ArrayList<>();
            // create adjacency list
            List<List<Integer>> adj = new ArrayList<>();
            // fill adjacency list
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
            for (int i = 0; i < edges.length; i++) {
                int u = edges[i][0];
                int v = edges[i][1];
                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            // create currenttime , lowest time , parent and visited array

            boolean[] visited = new boolean[V];
            int[] parent = new int[V];
            int[] intime = new int[V];
            int[] lowestt = new int[V];
            Arrays.fill(parent, -1);
            Arrays.fill(intime, -1);
            Arrays.fill(lowestt, -1);

            // running dfs
            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    DFS(i, -1, adj, visited, parent, intime, lowestt);
                }
            }

            for (int i = 0; i < bridgec.size(); i++) {
                int val1 = bridgec.get(i)[0];
                int val2 = bridgec.get(i)[1];
                if ((val1 == c && val2 == d) || (val1 == d && val2 == c)) {
                    return true;
                }
            }

            return false;

        }
    }
}