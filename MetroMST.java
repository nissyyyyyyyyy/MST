import java.util.*;

class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

public class MetroMST {

    static int[] parent;

    static int find(int x) {
        if (parent[x] == x)
            return x;
        return parent[x] = find(parent[x]);
    }

    static boolean union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa == pb)
            return false;

        parent[pa] = pb;
        return true;
    }

    public static void main(String[] args) {

        int n = 7;

        parent = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        Edge[] edges = {
                new Edge(0,1,4),
                new Edge(1,2,5),
                new Edge(2,3,6),
                new Edge(3,4,7),
                new Edge(4,5,8),
                new Edge(5,6,9),
                new Edge(0,6,10)
        };

        Arrays.sort(edges, Comparator.comparingInt(e -> e.w));

        int cost = 0;

        System.out.println("MST Edges:");

        for (Edge e : edges) {

            if (union(e.u, e.v)) {

                System.out.println(
                        e.u + " - " + e.v +
                        " : " + e.w);

                cost += e.w;
            }
        }

        System.out.println("Total Cost = " + cost);
    }
}