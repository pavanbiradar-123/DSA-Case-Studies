import java.util.*;

class Edge {
    String destination;
    int cost;

    Edge(String destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }
}

class Node implements Comparable<Node> {
    String vertex;
    int distance;

    Node(String vertex, int distance) {
        this.vertex = vertex;
        this.distance = distance;
    }

    @Override
    public int compareTo(Node other) {
        return this.distance - other.distance;
    }
}

public class ExpresswayDijkstra {

    private Map<String, List<Edge>> graph = new HashMap<>();

    void addEdge(String source, String destination, int cost) {
        graph.computeIfAbsent(source, k -> new ArrayList<>())
             .add(new Edge(destination, cost));

        graph.computeIfAbsent(destination, k -> new ArrayList<>());
    }

    void updateToll(String source, String destination, int newCost) {

        for (Edge edge : graph.get(source)) {
            if (edge.destination.equals(destination)) {
                edge.cost = newCost;
                break;
            }
        }
    }

    void shortestPath(String source, String destination) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String vertex : graph.keySet()) {
            dist.put(vertex, Integer.MAX_VALUE);
        }

        dist.put(source, 0);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Edge edge : graph.get(current.vertex)) {

                int newDist =
                        dist.get(current.vertex) + edge.cost;

                if (newDist < dist.get(edge.destination)) {

                    dist.put(edge.destination, newDist);
                    parent.put(edge.destination,
                               current.vertex);

                    pq.add(
                        new Node(edge.destination,
                                 newDist)
                    );
                }
            }
        }

        System.out.println("\nMinimum Toll Cost = "
                + dist.get(destination));

        List<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        System.out.print("Route : ");

        for (int i = 0; i < path.size(); i++) {

            System.out.print(path.get(i));

            if (i < path.size() - 1)
                System.out.print(" -> ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ExpresswayDijkstra expressway =
                new ExpresswayDijkstra();

        expressway.addEdge("KIR", "KHA", 10);
        expressway.addEdge("KIR", "LON", 20);
        expressway.addEdge("KHA", "KRD", 15);
        expressway.addEdge("LON", "KRD", 25);
        expressway.addEdge("KRD", "DEH", 20);
        expressway.addEdge("DEH", "PUN", 10);
        expressway.addEdge("LON", "PUN", 70);

        System.out.println(
                "Original Toll Route Calculation:"
        );

        expressway.shortestPath("KIR", "PUN");

        System.out.println(
                "\nUpdating Toll Due To Congestion..."
        );

        expressway.updateToll("KHA",
                              "KRD",
                              30);

        System.out.println(
                "\nRecomputed Route:"
        );

        expressway.shortestPath("KIR", "PUN");
    }
}