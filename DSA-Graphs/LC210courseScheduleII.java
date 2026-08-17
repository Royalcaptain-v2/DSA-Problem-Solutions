import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class LC210courseScheduleII {
    class Solution {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            for (int i = 0; i < numCourses; i++) {
                list.add(new ArrayList<>());
            }

            for (int i = 0; i < prerequisites.length; i++) {
                list.get(prerequisites[i][1]).add(prerequisites[i][0]);
            }
            int[] index = new int[numCourses];
            for (int i = 0; i < list.size(); i++) {
                for (int j = 0; j < list.get(i).size(); j++) {
                    index[list.get(i).get(j)]++;
                }
            }

            Queue<Integer> q = new LinkedList<>();
            for (int i = 0; i < index.length; i++) {
                if (index[i] == 0) {
                    q.offer(i);
                }
            }
            ArrayList<Integer> res = new ArrayList<>();
            while (!q.isEmpty()) {
                int val = q.poll();
                res.add(val);
                for (int j = 0; j < list.get(val).size(); j++) {
                    int neib = list.get(val).get(j);
                    index[neib]--;
                    if (index[neib] == 0) {
                        q.offer(neib);
                    }
                }
            }

            int[] ans = new int[numCourses];
            for (int i = 0; i < res.size(); i++) {
                ans[i] = res.get(i);
            }

            if (res.size() == numCourses) {
                return ans;
            }

            return new int[] {};
        }
    }
}
