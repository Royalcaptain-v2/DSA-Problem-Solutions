import java.util.Arrays;

public class BellmanFord {
    class Solution {
        public int[] bellmanFord(int V, int[][] edges, int src) {
            int exp = 100000000;
            // code here
            int[] dist = new int[V];
            Arrays.fill(dist, exp);
            dist[src] = 0;

            int iter = V - 1;
            for (int j = 1; j <= iter; j++) {
                for (int i = 0; i < edges.length; i++) {
                    int u = edges[i][0];
                    int v = edges[i][1];
                    int w = edges[i][2];
                    if (dist[u] != (exp) && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
            // detecting negative cycle
            for (int i = 0; i < edges.length; i++) {
                int u = edges[i][0];
                int v = edges[i][1];
                int w = edges[i][2];
                if (dist[u] != exp && dist[u] + w < dist[v]) {
                    return new int[] { -1 };
                }
            }

            return dist;

        }
    }

}
