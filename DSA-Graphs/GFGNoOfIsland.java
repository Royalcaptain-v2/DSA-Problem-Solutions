import java.util.ArrayList;
import java.util.List;

public class GFGNoOfIsland {
    class DisjointSet {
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

        public List<Integer> numOfIslands(int rows, int cols, int[][] operators) {
            // Your code here
            int n = rows;
            int m = cols;
            int cnt = 0;
            ArrayList<Integer> ans = new ArrayList<>();
            DisjointSet ds = new DisjointSet(n * m);
            boolean[][] visited = new boolean[n][m];

            int[] dr = { -1, 1, 0, 0 };
            int[] dc = { 0, 0, -1, 1 };
            for (int i = 0; i < operators.length; i++) {
                int row = operators[i][0];
                int col = operators[i][1];
                if (visited[row][col] == true) {
                    ans.add(cnt);
                    continue;
                }
                visited[row][col] = true;
                cnt++;
                for (int j = 0; j < 4; j++) {
                    int nrow = row + dr[j];
                    int ncol = col + dc[j];
                    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m) {
                        if (visited[nrow][ncol] == true) {
                            int node1 = row * m + col;
                            int node2 = nrow * m + ncol;
                            if (ds.findParent(node1) != ds.findParent(node2)) {
                                cnt--;
                                ds.unionbyRank(node1, node2);
                            }
                        }

                    }
                }
                ans.add(cnt);

            }
            return ans;

        }
    }
}
