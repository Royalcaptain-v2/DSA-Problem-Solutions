// Done using djikstra

public class LC1091ShortestBinaryPath {

    class Solution {
        public int shortestPathBinaryMatrix(int[][] grid) {
            int n = grid.length;
            if (grid[0][0] == 1) {
                return -1;
            }
            if (grid.length == 1) {
                return 1;
            }
            boolean[][] visited = new boolean[n][n];
            Queue<int[]> q = new LinkedList<>();
            visited[0][0] = true;
            q.offer(new int[] { 0, 0, 1 });

            int[] dirr = { -1, -1, 0, 1, 1, 1, 0, -1 };
            int[] dirc = { 0, -1, -1, -1, 0, 1, 1, 1 };
            int maxi = Integer.MIN_VALUE;
            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int row = curr[0];
                int col = curr[1];
                int dist = curr[2];
                if (row == n - 1 && col == n - 1) {
                    maxi = dist;
                    break;
                }
                for (int i = 0; i < 8; i++) {
                    int nrow = row + dirr[i];
                    int ncol = col + dirc[i];
                    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < n && grid[nrow][ncol] == 0) {
                        if (!visited[nrow][ncol]) {
                            visited[nrow][ncol] = true;
                            q.offer(new int[] { nrow, ncol, dist + 1 });
                        }
                    }
                }
            }

            if (maxi == Integer.MIN_VALUE) {
                return -1;
            }
            return maxi;

        }
    }
}