import java.util.*;

// But this will only work for connected graphs 
public class BFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n + 1; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n + 1];
        int node = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();
        q.offer(node);
        visited[node] = true;
        ArrayList<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int removed = q.poll();
            res.add(removed);
            // add neighbours of removed node now
            int size = adj.get(removed).size();
            for (int j = 0; j < size; j++) {
                int value = adj.get(removed).get(j);
                if (visited[value] == false) {
                    visited[value] = true;
                    q.offer(value);
                }

            }
        }
        for (int k = 0; k < res.size(); k++) {
            System.out.println(res.get(k));
        }

    }
}
