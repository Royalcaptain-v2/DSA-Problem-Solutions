import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LC126WordLadderII {
    class Solution {
        public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

            // CHANGED: return answer instead of integer
            List<List<String>> ans = new ArrayList<>();

            if (!wordList.contains(endWord))
                return ans; // CHANGED

            HashMap<String, ArrayList<String>> mp = new HashMap<>();

            if (!wordList.contains(beginWord))
                wordList.add(beginWord);

            for (String word : wordList) {
                for (int i = 0; i < word.length(); i++) {
                    String pattern = word.substring(0, i) + "*" + word.substring(i + 1);

                    mp.putIfAbsent(pattern, new ArrayList<>());
                    mp.get(pattern).add(word);
                }
            }

            // -------------------- CHANGED --------------------
            // Queue<String> ---> Queue<ArrayList<String>>
            Queue<ArrayList<String>> q = new LinkedList<>();

            ArrayList<String> start = new ArrayList<>();
            start.add(beginWord);
            q.offer(start);
            // -------------------------------------------------

            HashSet<String> visited = new HashSet<>();
            visited.add(beginWord);

            // CHANGED
            boolean found = false;

            // while(!q.isEmpty())
            while (!q.isEmpty() && !found) {

                int size = q.size();

                // CHANGED
                HashSet<String> levelVisited = new HashSet<>();

                for (int i = 0; i < size; i++) {

                    // CHANGED
                    ArrayList<String> path = q.poll();

                    // CHANGED
                    String word = path.get(path.size() - 1);

                    // CHANGED
                    if (word.equals(endWord)) {
                        ans.add(new ArrayList<>(path));
                        found = true;
                        continue;
                    }

                    for (int j = 0; j < word.length(); j++) {

                        String pattern = word.substring(0, j) + "*" + word.substring(j + 1);

                        if (!mp.containsKey(pattern))
                            continue;

                        for (String next : mp.get(pattern)) {

                            if (!visited.contains(next)) {

                                // CHANGED
                                levelVisited.add(next);

                                // CHANGED
                                ArrayList<String> newPath = new ArrayList<>(path);
                                newPath.add(next);

                                // CHANGED
                                q.offer(newPath);
                            }
                        }
                    }
                }

                // CHANGED
                visited.addAll(levelVisited);
            }

            // CHANGED
            return ans;
        }
    }
}
