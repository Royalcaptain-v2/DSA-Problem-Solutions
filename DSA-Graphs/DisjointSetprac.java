import java.util.ArrayList;

/**
 * DisjointSetprac
 */

class DisjointSet {
    ArrayList<Integer> size = new ArrayList<>();
    ArrayList<Integer> parent = new ArrayList<>();

    public DisjointSet(int n) {
        for (int i = 0; i <= n; i++) {
            size.add(1);
            parent.add(i);
        }
    }

    public int findParent(int node) {
        if (parent.get(node) == node) {
            return node;
        }

        int up_node = findParent(parent.get(node));
        parent.set(node, up_node);
        return up_node;
    }

    public void unionbySize(int u, int v) {
        int up_u = findParent(u);
        int up_v = findParent(v);
        if (up_u == up_v) {
            return;
        }

        if (size.get(up_u) < size.get(up_v)) {
            size.set(up_v, size.get(up_u) + size.get(up_v));
            parent.set(up_u, up_v);
        } else if (size.get(up_v) < size.get(up_u)) {
            size.set(up_u, size.get(up_v) + size.get(up_u));
            parent.set(up_v, up_u);
        } else {
            size.set(up_u, size.get(up_v) + size.get(up_u));
            parent.set(up_v, up_u);
        }
    }

}

public class DisjointSetprac {
    public static void main(String[] args) {
        DisjointSet ds = new DisjointSet(7);
        ds.unionbySize(1, 2);
        ds.unionbySize(2, 3);
        ds.unionbySize(4, 5);
        ds.unionbySize(6, 7);
        ds.unionbySize(5, 6);

        if (ds.findParent(3) == ds.findParent(7)) {
            System.out.println("Both " + 3 + " and " + 7 + " are connected");
        } else {
            System.out.println("Both " + 3 + " and " + 7 + " are not connected");
        }

        System.out.println("Doing union of 3 and 7");
        ds.unionbySize(3, 7);
        if (ds.findParent(3) == ds.findParent(7)) {
            System.out.println("Both " + 3 + " and " + 7 + " are connected");
        } else {
            System.out.println("Both " + 3 + " and " + 7 + " are not connected");
        }
    }
}
