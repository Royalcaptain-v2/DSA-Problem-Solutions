import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class LC721AccountsMerge {
    public class DisjointSet {
        public ArrayList<Integer> rank = new ArrayList<>();
        public ArrayList<Integer> parent = new ArrayList<>();

        public DisjointSet(int n) {
            for (int i = 0; i <= n; i++) {
                rank.add(0);
                parent.add(i);
            }
        }

        public int findParent(int node) {
            if (node == parent.get(node)) {
                return node;
            }

            int up_node = findParent(parent.get(node));
            parent.set(node, up_node);
            return up_node;

        }

        public void unionbyRank(int u, int v) {
            int up_u = findParent(u);
            int up_v = findParent(v);
            // if both have same parent then there is nothing to union on therefore
            if (up_u == up_v) {
                return;
            }
            if (rank.get(up_u) < rank.get(up_v)) {
                parent.set(up_u, up_v);
            } else if (rank.get(up_v) < rank.get(up_v)) {
                parent.set(up_v, up_u);
            } else {
                parent.set(up_v, up_u);
                rank.set(up_u, rank.get(up_u) + 1);
            }

        }
    }

    class Solution {
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            DisjointSet ds = new DisjointSet(accounts.size());
            HashMap<String, Integer> mp = new HashMap<>();
            for (int i = 0; i < accounts.size(); i++) {
                for (int j = 1; j < accounts.get(i).size(); j++) {
                    String mail = accounts.get(i).get(j);
                    if (mp.containsKey(mail)) {
                        ds.unionbyRank(mp.get(mail), i);
                    } else {
                        mp.put(mail, i);
                    }
                }
            }

            ArrayList<ArrayList<String>> merged = new ArrayList<>();
            for (int i = 0; i < accounts.size(); i++) {
                merged.add(new ArrayList<>());
            }

            for (String key : mp.keySet()) {
                int index = mp.get(key);
                int par = ds.findParent(index);
                if (!merged.get(par).contains(key)) {
                    merged.get(par).add(key);
                }
            }

            List<List<String>> res = new ArrayList<>();

            for (int i = 0; i < merged.size(); i++) {
                if (!merged.get(i).isEmpty()) {
                    Collections.sort(merged.get(i));
                    ArrayList<String> info = new ArrayList<>();
                    info.add(accounts.get(i).get(0));
                    for (int j = 0; j < merged.get(i).size(); j++) {
                        info.add(merged.get(i).get(j));
                    }
                    res.add(info);
                }
            }

            return res;

        }
    }
}
