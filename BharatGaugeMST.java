import java.util.*;

class Edge implements Comparable<Edge> {
    int source;
    int destination;
    int weight;

    Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

class UnionFind {
    int[] parent;
    int[] rank;

    UnionFind(int vertices) {
        parent = new int[vertices];
        rank = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }
}

public class BharatGaugeMST {

    static void kruskalMST(List<Edge> edges, int vertices) {

        Collections.sort(edges);

        UnionFind uf = new UnionFind(vertices);

        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        for (Edge edge : edges) {

            int rootSource = uf.find(edge.source);
            int rootDestination = uf.find(edge.destination);

            if (rootSource != rootDestination) {

                mst.add(edge);
                totalCost += edge.weight;

                uf.union(rootSource, rootDestination);

                System.out.println(
                        "Selected Edge: Station "
                                + edge.source + " - Station "
                                + edge.destination
                                + " Cost = " + edge.weight);
            }

            if (mst.size() == vertices - 1)
                break;
        }

        System.out.println("\nMinimum Spanning Tree:");
        for (Edge edge : mst) {
            System.out.println(
                    edge.source + " -- "
                            + edge.destination
                            + " : " + edge.weight);
        }

        System.out.println("\nTotal Electrification Cost = "
                + totalCost);
    }

    public static void main(String[] args) {

        int vertices = 6;

        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 500));
        edges.add(new Edge(0, 2, 700));
        edges.add(new Edge(1, 2, 300));
        edges.add(new Edge(1, 3, 800));
        edges.add(new Edge(2, 3, 600));
        edges.add(new Edge(2, 4, 900));
        edges.add(new Edge(3, 4, 400));
        edges.add(new Edge(3, 5, 1000));
        edges.add(new Edge(4, 5, 1150));

        kruskalMST(edges, vertices);
    }
}