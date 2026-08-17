import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class GFGAlienDic {
    class Solution {

        public String findOrder(String[] words) {

            HashMap<Character, ArrayList<Character>> map = new HashMap<>();

            // Initialize every character
            for (String word : words) {
                for (char ch : word.toCharArray()) {
                    map.putIfAbsent(ch, new ArrayList<>());
                }
            }

            int p1 = 0;
            int p2 = 1;

            while (p2 < words.length) {

                String s1 = words[p1];
                String s2 = words[p2];

                // Invalid case
                if (s1.length() > s2.length() && s1.startsWith(s2))
                    return "";

                int smallLength = Math.min(s1.length(), s2.length());

                for (int i = 0; i < smallLength; i++) {

                    if (s1.charAt(i) != s2.charAt(i)) {

                        // Avoid duplicate edges
                        if (!map.get(s1.charAt(i)).contains(s2.charAt(i))) {
                            map.get(s1.charAt(i)).add(s2.charAt(i));
                        }

                        break;
                    }
                }

                p1++;
                p2++;
            }

            // Compute indegree
            HashMap<Character, Integer> indegree = new HashMap<>();

            for (char ch : map.keySet()) {
                indegree.put(ch, 0);
            }

            for (char ch : map.keySet()) {
                for (char nei : map.get(ch)) {
                    indegree.put(nei, indegree.get(nei) + 1);
                }
            }

            Queue<Character> q = new LinkedList<>();

            for (char ch : indegree.keySet()) {
                if (indegree.get(ch) == 0) {
                    q.offer(ch);
                }
            }

            StringBuilder ans = new StringBuilder();

            while (!q.isEmpty()) {

                char curr = q.poll();
                ans.append(curr);

                for (char nei : map.get(curr)) {

                    indegree.put(nei, indegree.get(nei) - 1);

                    if (indegree.get(nei) == 0) {
                        q.offer(nei);
                    }
                }
            }

            if (ans.length() != indegree.size())
                return "";

            return ans.toString();
        }
    }
}
