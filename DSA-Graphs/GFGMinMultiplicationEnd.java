import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class GFGMinMultiplicationEnd {
    class Solution {
        public int minSteps(int[] arr, int start, int end) {
            // code here
            // there are not weights so use simple queue as
            // all weights are incremented by 1 only and they will be automatically
            // aligned

            if (start == end) {
                return 0;
            }
            int[] dist = new int[1000];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[start] = 0;

            Queue<int[]> q = new LinkedList<>();
            q.offer(new int[] { 0, start });

            while (!q.isEmpty()) {
                int[] curr = q.poll();
                int length = curr[0];
                int node = curr[1];
                for (int i = 0; i < arr.length; i++) {
                    int multival = (node * arr[i]) % 1000;
                    int valength = length + 1;
                    if (multival == end) {
                        return valength;
                    }
                    if (valength < dist[multival]) {
                        dist[multival] = valength;
                        q.offer(new int[] { valength, multival });
                    }
                }
            }

            return -1;

        }
    }

}
