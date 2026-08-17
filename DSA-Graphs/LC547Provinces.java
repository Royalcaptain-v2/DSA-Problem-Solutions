public class LC547Provinces {// using DFS
    class Solution {
        public boolean[] visited;

        public void DFS(int[][] isConnected, int i, int n) {
            visited[i] = true;
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && !visited[j]) {
                    DFS(isConnected, j, n);
                }
            }

        }

        public int findCircleNum(int[][] isConnected) {
            int n = isConnected.length;
            visited = new boolean[n];
            int provinces = 0;
            for (int i = 0; i < n; i++) {
                if (!visited[i]) {
                    provinces++;
                    DFS(isConnected, i, n);
                }
            }
            return provinces;

        }
    }
}

// Using disjoint sets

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
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        DisjointSet ds = new DisjointSet(n);
        for (int i = 0; i < isConnected.length; i++) {
            for (int j = 0; j < isConnected[i].length; j++) {
                if (isConnected[i][j] == 1) {
                    ds.unionbyRank(i, j);
                }
            }
        }

        List<Integer> provinces = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int par = ds.findParent(i);
            if (!provinces.contains(par)) {
                provinces.add(par);
            }
        }

        return provinces.size();
    }
}
