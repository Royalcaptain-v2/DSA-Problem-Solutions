import java.util.ArrayList;
import java.util.HashMap;

public class LC947StonesRemoved {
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
        public int removeStones(int[][] stones) {
            int maxRow = 0;
            int maxCol = 0;
            for (int[] stone : stones) {
                maxRow = Math.max(maxRow, stone[0]);
                maxCol = Math.max(maxCol, stone[1]);
            }

            DisjointSet ds = new DisjointSet(maxRow + maxCol + 2);
            HashMap<Integer, Integer> usedNodes = new HashMap<>();
            for (int[] stone : stones) {
                int u = stone[0];
                int v = stone[1] + maxRow + 1;
                ds.unionbyRank(u, v);
                usedNodes.put(u, 1);
                usedNodes.put(v, 1);

            }

            ArrayList<Integer> components = new ArrayList<>();
            for (int n : usedNodes.keySet()) {
                int par = ds.findParent(n);
                if (!components.contains(par)) {
                    components.add(par);
                }
            }

            return stones.length - components.size();

        }
    }
}
