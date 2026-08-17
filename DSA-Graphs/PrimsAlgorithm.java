import java.util.ArrayList;
import java.util.PriorityQueue;

public class PrimsAlgorithm {
    class Solution {
        public int spanningTree(int V, int[][] edges) {
            // code here
            ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < edges.length; i++) {
                adj.get(edges[i][0]).add(new int[] { edges[i][1], edges[i][2] });
                adj.get(edges[i][1]).add(new int[] { edges[i][0], edges[i][2] });
            }

            int sum = 0;
            boolean[] visited = new boolean[V];
            // ArrayList<int[]>mst = new ArrayList<>();
            PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            q.offer(new int[] { 0, 0, -1 });

            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int w = curr[0];
                int node = curr[1];
                int parent = curr[2];
                if (!visited[node]) {
                    for (int i = 0; i < adj.get(node).size(); i++) {
                        int neib = adj.get(node).get(i)[0];
                        int neibweight = adj.get(node).get(i)[1];
                        if (!visited[neib]) {
                            q.offer(new int[] { neibweight, neib, node });
                        }
                    }
                    sum = sum + w;
                    visited[node] = true;
                    // mst.add(new int[]{parent , node});
                }
            }

            return sum;

        }
    }

}
