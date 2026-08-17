import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class LC787CheapestFlights {
    class Solution {
        public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

            ArrayList<ArrayList<int[]>> list = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                list.add(new ArrayList<int[]>());
            }

            for (int i = 0; i < flights.length; i++) {
                list.get(flights[i][0]).add(new int[] { flights[i][1], flights[i][2] });

            }

            int row = flights[0].length;
            int col = flights.length;
            int[] dist = new int[n];
            int stops = -1;
            Queue<int[]> q = new LinkedList<>();
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;
            q.offer(new int[] { 0, src });
            while (!q.isEmpty() && stops < k) {
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    int[] curr = q.poll();
                    int d = curr[0];
                    int nnode = curr[1];
                    // System.out.println("new node is "+nnode);
                    for (int j = 0; j < list.get(nnode).size(); j++) {
                        int newnodeweight = list.get(nnode).get(j)[1];
                        // System.out.println("neib node is "+list.get(nnode).get(j)[0]);
                        int w = d + newnodeweight;
                        int newnode = list.get(nnode).get(j)[0];
                        // System.out.println("dist node "+dist[list.get(nnode).get(j)[0]]);
                        // System.out.println("added weight "+w);

                        if (w < dist[newnode]) {
                            dist[newnode] = w;
                            // System.out.println(dist[list.get(nnode).get(j)[0]]);
                            q.offer(new int[] { w, newnode });
                        }
                    }
                }
                stops = stops + 1;
                System.out.println("value of stops " + stops);
            }
            if (dist[dst] == Integer.MAX_VALUE) {
                return -1;
            }
            return dist[dst];

        }
    }
}
