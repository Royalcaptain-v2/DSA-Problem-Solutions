import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class LC1976NumberOfWaysDestination {

    class Solution {
        int mod = 1000000007;

        public int countPaths(int n, int[][] roads) {

            ArrayList<ArrayList<long[]>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < roads.length; i++) {
                adj.get(roads[i][0]).add(new long[] { roads[i][1], roads[i][2] });
                adj.get(roads[i][1]).add(new long[] { roads[i][0], roads[i][2] });
            }

            long[] dist = new long[n];
            Arrays.fill(dist, Long.MAX_VALUE);
            dist[0] = 0;

            PriorityQueue<long[]> q = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
            q.offer(new long[] { 0, 0 });

            long[] path = new long[n];
            path[0] = 1;

            while (!q.isEmpty()) {

                long[] curr = q.poll();

                long weight = curr[0];
                int node = (int) curr[1];

                for (int i = 0; i < adj.get(node).size(); i++) {

                    int neib = (int) adj.get(node).get(i)[0];
                    long neibweight = adj.get(node).get(i)[1];

                    long totalweight = weight + neibweight;

                    if (totalweight < dist[neib]) {

                        dist[neib] = totalweight;
                        path[neib] = path[node];

                        q.offer(new long[] { totalweight, neib });

                    } else if (totalweight == dist[neib]) {

                        path[neib] = (path[neib] + path[node]) % mod;
                    }
                }
            }

            return (int) (path[n - 1] % mod);
        }
    }
}