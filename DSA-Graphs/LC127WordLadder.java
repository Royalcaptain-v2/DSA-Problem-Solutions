import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LC127WordLadder
 */
public class LC127WordLadder {

    class Solution {
        public int ladderLength(String beginWord, String endWord, List<String> wordList) {
            if (!wordList.contains(endWord)) {
                return 0;
            }
            HashSet<String> visited = new HashSet<>();
            HashMap<String, ArrayList<String>> mp = new HashMap();
            wordList.add(beginWord);
            for (String word : wordList) {
                for (int i = 0; i < beginWord.length(); i++) {
                    String pattern = word.substring(0, i) + '*' + word.substring(i + 1);
                    if (!mp.containsKey(pattern)) {
                        mp.put(pattern, new ArrayList<>());
                    }

                    mp.get(pattern).add(word);
                }
            }

            int len = 1;
            Queue<String> q = new LinkedList<>();
            q.offer(beginWord);
            while (!q.isEmpty()) {
                int qsize = q.size();
                for (int i = 0; i < qsize; i++) {
                    String key = q.poll();
                    visited.add(key);
                    if (key.equals(endWord)) {
                        return len;
                    }
                    for (int j = 0; j < beginWord.length(); j++) {
                        String pattern = key.substring(0, j) + '*' + key.substring(j + 1);
                        for (String pat : mp.get(pattern)) {
                            if (!visited.contains(pat)) {
                                visited.add(pat);
                                q.offer(pat);
                            }
                        }
                    }
                }
                len += 1;
            }
            return 0;

        }
    }
}