import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class GFGDjikstra {
    class Solution {
        public int[] dijkstra(int V, int[][] edges, int src) {
            // code here
            ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < edges.length; i++) {
                adj.get(edges[i][0]).add(new int[] { edges[i][1], edges[i][2] });
                adj.get(edges[i][1]).add(new int[] { edges[i][0], edges[i][2] });

            }

            int[] dist = new int[V];
            Arrays.fill(dist, Integer.MAX_VALUE);

            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

            dist[src] = 0;
            pq.offer(new int[] { 0, src });

            while (!pq.isEmpty()) {
                int[] curr = pq.poll();
                int d = curr[0];
                int n = curr[1];
                for (int i = 0; i < adj.get(n).size(); i++) {
                    int neib = adj.get(n).get(i)[0];
                    int weig = adj.get(n).get(i)[1];
                    int distSum = d + weig;
                    if (dist[neib] > distSum) {
                        dist[neib] = distSum;
                        pq.offer(new int[] { distSum, neib });
                    }

                }
            }

            return dist;
        }
    }
}
