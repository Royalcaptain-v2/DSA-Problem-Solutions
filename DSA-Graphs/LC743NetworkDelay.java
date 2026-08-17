import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class LC743NetworkDelay {
    class Solution {
        public int networkDelayTime(int[][] times, int n, int k) {
            // nodes n // src = k

            int[] distance = new int[n + 1];
            Arrays.fill(distance, Integer.MAX_VALUE);
            distance[k] = 0;
            List<List<int[]>> adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < times.length; i++) {
                adj.get(times[i][0]).add(new int[] { times[i][1], times[i][2] });
            }

            PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            q.offer(new int[] { 0, k });

            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int dist = curr[0];
                int node = curr[1];
                for (int i = 0; i < adj.get(node).size(); i++) {
                    int neibdist = adj.get(node).get(i)[1];
                    int neib = adj.get(node).get(i)[0];
                    if (dist + neibdist < distance[neib]) {
                        distance[neib] = dist + neibdist;
                        q.offer(new int[] { distance[neib], neib });
                    }
                }
            }

            int maxi = Integer.MIN_VALUE;
            for (int i = 1; i < n + 1; i++) {
                maxi = Math.max(maxi, distance[i]);
            }

            if (maxi == Integer.MAX_VALUE)
                return -1;
            return maxi;
        }

    }
}
