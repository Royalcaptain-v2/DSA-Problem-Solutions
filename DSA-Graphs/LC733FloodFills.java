public class LC733FloodFills {

    class Solution {
        public boolean visited[][];

        public void DFS(int[][] image, int sr, int sc, int color, int n, int m, int initialcolor) {
            if (sr < 0 || sr >= n || sc < 0 || sc >= m) {
                return;
            }
            if (visited[sr][sc] || image[sr][sc] != initialcolor) {
                return;
            }
            visited[sr][sc] = true;
            image[sr][sc] = color;
            int arr1[] = { 1, -1, 0, 0 };
            int arr2[] = { 0, 0, 1, -1 };
            for (int i = 0; i < arr1.length; i++) {
                DFS(image, sr + arr1[i], sc + arr2[i], color, n, m, initialcolor);
            }
        }

        public int[][] floodFill(int[][] image, int sr, int sc, int color) {
            int n = image.length;
            int m = image[0].length;
            visited = new boolean[n][m];
            DFS(image, sr, sc, color, n, m, image[sr][sc]);
            return image;
        }
    }

}