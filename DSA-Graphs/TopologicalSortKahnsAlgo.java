import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSortKahnsAlgo {
    class Solution {

        public ArrayList<Integer> topoSort(int V, int[][] edges) {

            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < edges.length; i++) {
                adj.get(edges[i][0]).add(edges[i][1]);
            }

            int[] indegree = new int[V];
            ArrayList<Integer> res = new ArrayList<>();
            for (int i = 0; i < adj.size(); i++) {
                for (int j = 0; j < adj.get(i).size(); j++) {
                    indegree[adj.get(i).get(j)]++;
                }
            }

            Queue<Integer> q = new LinkedList<>();
            for (int i = 0; i < V; i++) {
                if (indegree[i] == 0) {
                    q.offer(i);
                }
            }

            while (!q.isEmpty()) {
                int front = q.poll();

                // indegree we know is zero we add it in queue
                res.add(front);
                for (int i = 0; i < adj.get(front).size(); i++) {
                    int padosi = adj.get(front).get(i);
                    indegree[padosi]--;
                    if (indegree[padosi] == 0) {
                        q.offer(padosi);
                    }
                }
            }
            return res;
        }
    }

}
