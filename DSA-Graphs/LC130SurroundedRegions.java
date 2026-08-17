public class LC130SurroundedRegions {
    class Solution {
        int[] arr1 = { 1, -1, 0, 0 };
        int[] arr2 = { 0, 0, 1, -1 };

        public void DFS(char[][] board, int i, int j, int n, int m) {
            if (i < 0 || i >= n || j < 0 || j >= m) {
                return;
            }
            if (board[i][j] != 'O') {
                return;
            }
            board[i][j] = 'S';
            for (int k = 0; k < 4; k++) {
                DFS(board, i + arr1[k], j + arr2[k], n, m);
            }

        }

        public void solve(char[][] board) {
            int n = board.length;
            int m = board[0].length;
            for (int j = 0; j < m; j++) {
                if (board[0][j] == 'O') {
                    DFS(board, 0, j, n, m);
                }
                if (board[n - 1][j] == 'O') {
                    DFS(board, n - 1, j, n, m);
                }
            }
            for (int i = 0; i < n; i++) {
                if (board[i][0] == 'O') {
                    DFS(board, i, 0, n, m);
                }
                if (board[i][m - 1] == 'O') {
                    DFS(board, i, m - 1, n, m);
                }
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (board[i][j] == 'S') {
                        board[i][j] = 'O';
                    } else if (board[i][j] == 'O') {
                        board[i][j] = 'X';
                    }
                }
            }
        }
    }
}
