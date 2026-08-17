import java.util.Arrays;

public class LC1334CityWithSmallestThreshold {
    class Solution {
        public int findTheCity(int n, int[][] edges, int distanceThreshold) {
            int[][] cost = new int[n][n];
            for (int i = 0; i < cost.length; i++) {
                Arrays.fill(cost[i], Integer.MAX_VALUE);

            }
            for (int i = 0; i < cost.length; i++) {
                for (int j = 0; j < cost.length; j++) {
                    if (i == j) {
                        cost[i][j] = 0;
                    }
                }
            }

            for (int i = 0; i < edges.length; i++) {
                cost[edges[i][0]][edges[i][1]] = edges[i][2];
                cost[edges[i][1]][edges[i][0]] = edges[i][2];
            }

            for (int via = 0; via < n; via++) {
                for (int i = 0; i < cost.length; i++) {
                    for (int j = 0; j < cost.length; j++) {
                        if (cost[i][via] == Integer.MAX_VALUE || cost[via][j] == Integer.MAX_VALUE) {
                            continue;
                        }
                        int newcost = cost[i][via] + cost[via][j];
                        if (newcost < cost[i][j]) {
                            cost[i][j] = newcost;
                        }
                    }
                }
            }

            int bigNum = 0;
            int bigSum = Integer.MAX_VALUE;

            for (int i = 0; i < cost.length; i++) {
                int sum = 0;
                for (int j = 0; j < cost.length; j++) {
                    if (cost[i][j] <= distanceThreshold) {
                        sum = sum + 1;
                    }
                }
                if (sum <= bigSum) {
                    bigSum = sum;
                    bigNum = i;
                }
            }

            return bigNum;

        }
    }
}
