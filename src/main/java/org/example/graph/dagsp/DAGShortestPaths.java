package org.example.graph.dagsp;

import org.example.graph.Edge;
import org.example.graph.Graph;

import java.util.*;

public class DAGShortestPaths {

    public static void analyze(Graph g) {
        System.out.println("\n=== DAG Shortest / Longest Paths ===");
        List<Integer> topo = topologicalOrder(g);
        shortestPath(g, topo, 0);
        longestPath(g, topo, 0);
    }

    private static void shortestPath(Graph g, List<Integer> topo, int src) {
        double[] dist = new double[g.n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[src] = 0;
        for (int u : topo)
            if (dist[u] != Double.POSITIVE_INFINITY)
                for (Edge e : g.adj.get(u))
                    dist[e.to] = Math.min(dist[e.to], dist[u] + e.weight);

        System.out.println("Shortest distances from " + src + ":");
        for (int i = 0; i < g.n; i++)
            System.out.println("  to " + i + " = " + dist[i]);
    }

    private static void longestPath(Graph g, List<Integer> topo, int src) {
        double[] dist = new double[g.n];
        Arrays.fill(dist, Double.NEGATIVE_INFINITY);
        dist[src] = 0;
        for (int u : topo)
            for (Edge e : g.adj.get(u))
                dist[e.to] = Math.max(dist[e.to], dist[u] + e.weight);

        double max = Arrays.stream(dist).max().orElse(0);
        System.out.println("\nCritical path length = " + max);
    }

    private static List<Integer> topologicalOrder(Graph g) {
        int[] indeg = new int[g.n];
        for (Edge e : g.edges) indeg[e.to]++;
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < g.n; i++) if (indeg[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int v = q.poll();
            order.add(v);
            for (Edge e : g.adj.get(v))
                if (--indeg[e.to] == 0) q.add(e.to);
        }
        return order;
    }
}
