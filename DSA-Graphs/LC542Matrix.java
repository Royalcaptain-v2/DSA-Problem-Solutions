import java.util.LinkedList;
import java.util.Queue;

public class LC542Matrix {
    class Solution {
        public boolean[][] visited;
        public int[][] distance;

        public int[][] updateMatrix(int[][] mat) {
            int n = mat.length;
            int m = mat[0].length;
            visited = new boolean[n][m];
            distance = new int[n][m];
            Queue<int[]> q = new LinkedList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (mat[i][j] == 0) {
                        visited[i][j] = true;
                        distance[i][j] = 0;
                        q.offer(new int[] { i, j });
                    } else {
                        distance[i][j] = Integer.MAX_VALUE;
                    }
                }
            }

            int[] arr1 = { 1, -1, 0, 0 };
            int[] arr2 = { 0, 0, 1, -1 };
            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int size = q.size();
                for (int j = 0; j < arr1.length; j++) {
                    int newrow = curr[0] + arr1[j];
                    int newcol = curr[1] + arr2[j];
                    if (newrow >= 0 && newrow < n && newcol >= 0 && newcol < m && !visited[newrow][newcol]) {
                        visited[newrow][newcol] = true;
                        distance[newrow][newcol] = distance[curr[0]][curr[1]] + 1;
                        q.offer(new int[] { newrow, newcol });
                    }

                }
            }
            return distance;

        }
    }
}
