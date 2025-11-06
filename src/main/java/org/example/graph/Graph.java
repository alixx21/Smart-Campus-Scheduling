package org.example.graph;

import org.json.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Graph {
    public int n;
    public List<Edge> edges = new ArrayList<>();
    public List<List<Edge>> adj = new ArrayList<>();
    public List<List<Integer>> adjSimple = new ArrayList<>();

    public Graph(String filePath) throws IOException {
        String json = Files.readString(Paths.get(filePath));
        JSONObject obj = new JSONObject(json);
        n = obj.getInt("n");
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            adjSimple.add(new ArrayList<>());
        }

        JSONArray arr = obj.getJSONArray("edges");
        for (int i = 0; i < arr.length(); i++) {
            JSONObject e = arr.getJSONObject(i);
            int u = e.getInt("u"), v = e.getInt("v"), w = e.getInt("w");
            Edge edge = new Edge(u, v, w);
            edges.add(edge);
            adj.get(u).add(edge);
            adjSimple.get(u).add(v);
        }
    }
}
