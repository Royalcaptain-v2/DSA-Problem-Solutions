import java.util.*;

public class DFS {
    static ArrayList<ArrayList<Integer>> adj;
    static boolean[] visited;

    public static void dfs(int node) {
        visited[node] = true;
        System.out.println(node);
        for (int i = 0; i < adj.get(node).size(); i++) {
            if (!visited[adj.get(node).get(i)]) {
                dfs(adj.get(node).get(i));
            }
        }
        return;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        adj = new ArrayList<>();
        int n = sc.nextInt();
        int m = sc.nextInt();
        visited = new boolean[n];

        for (int i = 0; i < n + 1; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int node = sc.nextInt();
        dfs(node);
    }
}
