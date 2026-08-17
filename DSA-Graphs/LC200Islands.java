public @interface LC200Islands {
    // MY WAY of doing

    class Solution {
        boolean[][] visited;

        public void DFS(char[][] grid, int row, int col, int m, int n) {
            if (grid[row][col] == '0' || visited[row][col]) {
                return;
            }
            visited[row][col] = true;
            row++;
            if (row < m && row >= 0) {
                DFS(grid, row, col, m, n);
            }
            row--;
            row--;
            if (row < m && row >= 0) {
                DFS(grid, row, col, m, n);
            }
            row++;
            col++;
            if (col < n && col >= 0) {
                DFS(grid, row, col, m, n);
            }
            col--;
            col--;
            if (col < n && col >= 0) {
                DFS(grid, row, col, m, n);
            }
            col++;

        }

        public int numIslands(char[][] grid) {
            int islands = 0;
            int m = grid.length;
            int n = grid[0].length;
            visited = new boolean[m][n];
            for (int row = 0; row < m; row++) {
                for (int col = 0; col < n; col++) {
                    if (grid[row][col] == '1' && !visited[row][col]) {
                        islands++;
                        DFS(grid, row, col, m, n);
                    }
                }
            }
            return islands;
        }
    }
}

class Islands {
    boolean[][] visited;

    public void DFS(char[][] grid, int row, int col, int m, int n) {
        if (row < 0 || row >= m || col < 0 || col >= n)
            return; // boundary
        if (grid[row][col] == '0' || visited[row][col])
            return; // water ya visited

        visited[row][col] = true;

        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        for (int d = 0; d < 4; d++) {
            DFS(grid, row + dr[d], col + dc[d], m, n);
        }
    }
}