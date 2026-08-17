public class LC1020NumOfEnclaves {
    class Solution {
        public boolean[][] visited;
        public int[] a1 = { 0, 0, 1, -1 };
        public int[] b1 = { 1, -1, 0, 0 };

        public void DFS(int[][] grid, int row, int col) {
            for (int k = 0; k < a1.length; k++) {
                int newrow = row + a1[k];
                int newcol = col + b1[k];
                if (newrow >= 0 && newrow < grid.length && newcol >= 0 && newcol < grid[0].length) {
                    if (!visited[newrow][newcol] && grid[newrow][newcol] != 0) {
                        visited[newrow][newcol] = true;
                        DFS(grid, newrow, newcol);
                    }
                }
            }
        }

        public int numEnclaves(int[][] grid) {
            int cnt = 0;
            int m = grid.length;
            int n = grid[0].length;
            visited = new boolean[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] != 0 && !visited[i][j]) {
                        if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                            visited[i][j] = true;
                            DFS(grid, i, j);
                        }
                    }
                }
            }
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] != 0 && !visited[i][j]) {
                        visited[i][j] = true;
                        cnt++;
                    }
                }
            }

            return cnt;
        }
    }
}
