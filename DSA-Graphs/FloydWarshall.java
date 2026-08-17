public class FloydWarshall {
    class Solution {
        public void floydWarshall(int[][] dist) {
            // Code here
            int exp = 100000000;
            int n = dist.length;
            for (int via = 0; via < n; via++) {
                for (int i = 0; i < dist.length; i++) {
                    for (int j = 0; j < dist.length; j++) {
                        if (dist[i][via] == exp || dist[via][j] == exp) {
                            continue;
                        }
                        int newdist = dist[i][via] + dist[via][j];
                        if (newdist < dist[i][j]) {
                            dist[i][j] = newdist;
                        }
                    }
                }
            }
        }
    }
}
