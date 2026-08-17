import java.util.PriorityQueue;

public class LC778SwimRisingWater {
    class Solution {
        public int swimInWater(int[][] grid) {
            int n = grid.length;
            boolean[][] visited = new boolean[n][n];
            PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            q.offer(new int[] { grid[0][0], 0, 0 });
            visited[0][0] = true;
            int maxNum = Integer.MIN_VALUE;
            int[] dr = { 1, -1, 0, 0 };
            int[] dc = { 0, 0, 1, -1 };
            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int node = curr[0];
                int row = curr[1];
                int col = curr[2];
                maxNum = Math.max(maxNum, node);
                if (row == n - 1 && col == n - 1) {
                    break;
                }
                for (int i = 0; i < 4; i++) {
                    int nrow = row + dr[i];
                    int ncol = col + dc[i];
                    if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < n) {
                        if (!visited[nrow][ncol]) {
                            visited[nrow][ncol] = true;
                            q.offer(new int[] { grid[nrow][ncol], nrow, ncol });
                        }
                    }
                }

            }

            return maxNum;
        }
    }
}
