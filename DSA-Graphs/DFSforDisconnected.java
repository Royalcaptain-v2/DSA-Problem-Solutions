import java.util.*;

public class DFSforDisconnected {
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

        // claude kehra hai safety ke lie lelo zaroori nahi hai
        // visited = new boolean[n + 1];
        visited = new boolean[n];

        // ab samjha claude isliye safety dera tha kyunki
        // wo sochra tha ham 1 based indexing pe chalre hain kyunki hamne har baar ek
        // arraylist jada li hai
        // for (int i = 0; i < n + 1; i++) {
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // safety me ek sapce badhayi thi to use bhi access karre hain
        // for (int i = 0; i <= n; i++) {
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i);
            }
        }
    }
}
