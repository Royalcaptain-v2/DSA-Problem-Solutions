import java.util.*; 

class Solution {
    public int[] colored;

    public boolean DFS(int node, int color, ArrayList<ArrayList<Integer>> adj) {
        colored[node] = color;
        for (int i = 0; i < adj.get(node).size(); i++) {
            if (colored[adj.get(node).get(i)] == -1) {
                if (DFS(adj.get(node).get(i), 1 - color, adj) == false) {
                    return false;
                }
            } else if (colored[adj.get(node).get(i)] != -1) {
                if (colored[adj.get(node).get(i)] == colored[node]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean possibleBipartition(int n, int[][] dislikes) {
        colored = new int[n + 1];
        Arrays.fill(colored, -1);
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < dislikes.length; i++) {
            adj.get(dislikes[i][0]).add(dislikes[i][1]);
            adj.get(dislikes[i][1]).add(dislikes[i][0]);
        }

        for (int i = 1; i < adj.size(); i++) {
            if (colored[i] == -1) {
                if (DFS(i, 1, adj) == false) {
                    return false;
                }
            }
        }
        return true;

    }
}