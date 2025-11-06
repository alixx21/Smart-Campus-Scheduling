package org.example.graph.topo;

import java.util.*;

public class TopologicalSorter {

    public static List<Integer> sort(List<List<Integer>> dag) {
        int n = dag.size();
        int[] indeg = new int[n];
        for (int i = 0; i < n; i++)
            for (int j : dag.get(i)) indeg[j]++;

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int v = q.poll();
            order.add(v);
            for (int u : dag.get(v))
                if (--indeg[u] == 0) q.add(u);
        }
        return order;
    }
}
