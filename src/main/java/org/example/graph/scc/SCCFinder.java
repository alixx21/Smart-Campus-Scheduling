package org.example.graph.scc;

import org.example.graph.Edge;
import org.example.graph.Graph;

import java.util.*;

public class SCCFinder {

    public static List<List<Integer>> findSCCs(Graph g) {
        boolean[] vis = new boolean[g.n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < g.n; i++)
            if (!vis[i]) dfs1(g, i, vis, st);

        List<List<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < g.n; i++) rev.add(new ArrayList<>());
        for (Edge e : g.edges) rev.get(e.to).add(e.from);

        Arrays.fill(vis, false);
        List<List<Integer>> comps = new ArrayList<>();
        while (!st.isEmpty()) {
            int v = st.pop();
            if (!vis[v]) {
                List<Integer> comp = new ArrayList<>();
                dfs2(v, rev, vis, comp);
                comps.add(comp);
            }
        }
        return comps;
    }

    private static void dfs1(Graph g, int v, boolean[] vis, Stack<Integer> st) {
        vis[v] = true;
        for (int nxt : g.adjSimple.get(v))
            if (!vis[nxt]) dfs1(g, nxt, vis, st);
        st.push(v);
    }

    private static void dfs2(int v, List<List<Integer>> rev, boolean[] vis, List<Integer> comp) {
        vis[v] = true;
        comp.add(v);
        for (int nxt : rev.get(v))
            if (!vis[nxt]) dfs2(nxt, rev, vis, comp);
    }

    public static Map<Integer, Integer> mapComponents(List<List<Integer>> comps) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < comps.size(); i++)
            for (int node : comps.get(i))
                map.put(node, i);
        return map;
    }

    public static List<List<Integer>> buildCondensation(Graph g, Map<Integer, Integer> comp) {
        int c = new HashSet<>(comp.values()).size();
        List<Set<Integer>> tmp = new ArrayList<>();
        for (int i = 0; i < c; i++) tmp.add(new HashSet<>());
        for (Edge e : g.edges) {
            int a = comp.get(e.from), b = comp.get(e.to);
            if (a != b) tmp.get(a).add(b);
        }
        List<List<Integer>> dag = new ArrayList<>();
        for (Set<Integer> s : tmp) dag.add(new ArrayList<>(s));
        return dag;
    }
}
