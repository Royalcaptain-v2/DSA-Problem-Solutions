import java.util.LinkedList;
import java.util.Queue;

public class LC994RottingOranges {
    class Solution {
        public int orangesRotting(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            boolean[][] visited = new boolean[m][n];

            int fresh = 0;
            Queue<int[]> q = new LinkedList<>();
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == 2) {
                        q.offer(new int[] { i, j });
                    } else if (grid[i][j] == 1) {
                        fresh++;
                    }
                }
            }

            if (fresh == 0) {
                return 0;
            }

            int minutes = 0;
            int[] dr = { 1, -1, 0, 0 };
            int[] dc = { 0, 0, 1, -1 };
            while (!q.isEmpty() && fresh > 0) {
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    int[] curr = q.poll();
                    int row = curr[0];
                    int col = curr[1];
                    visited[row][col] = true;
                    for (int j = 0; j < 4; j++) {
                        int newrow = row + dr[j];
                        int newcol = col + dc[j];
                        if (newrow >= 0 && newrow < m && newcol >= 0 && newcol < n && grid[newrow][newcol] == 1) {
                            grid[newrow][newcol] = 2;
                            fresh--;
                            q.offer(new int[] { newrow, newcol });
                        }
                    }
                }

                minutes++;
            }

            if (fresh > 0) {
                return -1;
            }
            return minutes;

        }
    }
}
