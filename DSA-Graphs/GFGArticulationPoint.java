import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class GFGArticulationPoint {
    class Solution {

        int time = 0;
        HashSet<Integer> points;

        public void DFS(int node, int par, ArrayList<ArrayList<Integer>> adj,
                boolean[] visited, int[] intime, int[] lowestt) {
            visited[node] = true;
            lowestt[node] = time;
            intime[node] = time;
            time++;
            int child = 0;
            for (int i = 0; i < adj.get(node).size(); i++) {
                int neib = adj.get(node).get(i);
                if (neib == par) {
                    continue;
                }
                if (!visited[neib]) {
                    DFS(neib, node, adj, visited, intime, lowestt);

                    // backtrack ke bad child++ hone chiye beech me nahi
                    // child ka matlab hai:

                    // Kitni independent DFS branches root se start hui?

                    // Agar 1 branch hai, to poora graph usi branch ke andar hai. Root hatane par
                    // woh branch apne aap connected rehti hai.
                    // Agar 2 ya zyada branches hain, to root hi un branches ko jod raha tha. Root
                    // hatate hi branches alag ho jaati hain.
                    child++;
                    // before backtracking update the lowtime of parent
                    // and check bridge
                    lowestt[node] = Math.min(lowestt[node], lowestt[neib]);
                    // checking bridge
                    if (lowestt[neib] >= intime[node] && par != -1) {
                        // bridges in graph me har baar do alag node store hore the par isme har baar
                        // ek hi node store karna padhta hai isliye hashset lelo duplicate ni honge
                        points.add(node);
                    }
                } else {
                    lowestt[node] = Math.min(intime[neib], lowestt[node]);
                }

            }
            if (par == -1 && child > 1) {
                points.add(node);
            }

        }

        // Function to return Breadth First Traversal of given graph.
        public ArrayList<Integer> articulationPoints(int V,
                ArrayList<ArrayList<Integer>> adj) {

            points = new HashSet<>();
            boolean[] visited = new boolean[V];
            int[] intime = new int[V];
            int[] lowestt = new int[V];
            Arrays.fill(intime, -1);
            Arrays.fill(lowestt, -1);

            // running dfs
            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    DFS(i, -1, adj, visited, intime, lowestt);
                }
            }

            ArrayList<Integer> values = new ArrayList<>();
            for (int point : points) {
                values.add(point);
            }
            Collections.sort(values);
            if (values.isEmpty()) {
                values.add(-1);
            }
            return values;

        }
    }
}
