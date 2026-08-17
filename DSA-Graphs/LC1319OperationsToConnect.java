import java.util.ArrayList;

public class LC1319OperationsToConnect {

    public class DisjointSet {
        public ArrayList<Integer> rank = new ArrayList<>();
        public ArrayList<Integer> parent = new ArrayList<>();

        public DisjointSet(int n) {
            for (int i = 0; i <= n; i++) {
                rank.add(0);
                parent.add(i);
            }
        }

        public int findParent(int node) {
            if (node == parent.get(node)) {
                return node;
            }

            int up_node = findParent(parent.get(node));
            parent.set(node, up_node);
            return up_node;

        }

        public void unionbyRank(int u, int v) {
            int up_u = findParent(u);
            int up_v = findParent(v);
            // if both have same parent then there is nothing to union on therefore
            if (up_u == up_v) {
                return;
            }
            if (rank.get(up_u) < rank.get(up_v)) {
                parent.set(up_u, up_v);
            } else if (rank.get(up_v) < rank.get(up_v)) {
                parent.set(up_v, up_u);
            } else {
                parent.set(up_v, up_u);
                rank.set(up_u, rank.get(up_u) + 1);
            }

        }
    }

    class Solution {
        public int makeConnected(int n, int[][] connections) {
            DisjointSet ds = new DisjointSet(n);
            int count = 0;
            for (int i = 0; i < connections.length; i++) {
                int u = connections[i][0];
                int v = connections[i][1];
                if (ds.findParent(u) == ds.findParent(v)) {
                    count++;
                } else {
                    ds.unionbyRank(u, v);
                }
            }

            ArrayList<Integer> components = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                int par = ds.findParent(i);
                if (!components.contains(par)) {
                    components.add(par);
                }
            }

            int numOfComponents = components.size();
            int numOfWires = count;
            if (numOfWires >= numOfComponents - 1) {
                return numOfComponents - 1;
            }
            return -1;

        }
    }
}
