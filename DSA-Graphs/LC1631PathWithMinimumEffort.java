import java.util.Arrays;
import java.util.PriorityQueue;

public class LC1631PathWithMinimumEffort {
    class Solution {
        public int minimumEffortPath(int[][] heights) {
            int row = heights.length;
            int col = heights[0].length;
            int[][] diff = new int[row][col];
            for (int i = 0; i < row; i++) {
                Arrays.fill(diff[i], Integer.MAX_VALUE);
            }
            PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            diff[0][0] = 0;
            q.offer(new int[] { 0, 0, 0 });
            int[] xa = { 1, -1, 0, 0 };
            int[] ya = { 0, 0, -1, 1 };
            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int d = curr[0];
                int x = curr[1];
                int y = curr[2];
                for (int i = 0; i < 4; i++) {
                    int xnew = x + xa[i];
                    int ynew = y + ya[i];
                    if (xnew >= 0 && xnew < row && ynew >= 0 && ynew < col) {
                        int maxdiff = Math.max(d, Math.abs(heights[xnew][ynew] - heights[x][y]));
                        if (diff[xnew][ynew] > maxdiff) {
                            diff[xnew][ynew] = maxdiff;
                            q.offer(new int[] { diff[xnew][ynew], xnew, ynew });
                        }
                    }
                }
            }
            return diff[row - 1][col - 1];
        }
    }
}
