package org.example;

import org.example.graph.*;
import org.example.graph.scc.*;
import org.example.graph.topo.*;
import org.example.graph.dagsp.*;
import org.example.utils.GraphUtils;
import java.util.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.println("Choose dataset size: small / medium / large");
        String size = sc.nextLine();
        System.out.println("Enter dataset number (1, 2, or 3): ");
        int num = sc.nextInt();

        String filePath = "data/" + size + "_" + num + ".json";
        Graph g = new Graph(filePath);

        System.out.println(" Loaded graph from " + filePath);
        System.out.println("Nodes: " + g.n + " | Edges: " + g.edges.size() + "\n");


        GraphUtils.startTimer();
        List<List<Integer>> sccs = SCCFinder.findSCCs(g);
        GraphUtils.endTimer("SCC Finder");

        System.out.println("\n=== Strongly Connected Components ===");
        GraphUtils.printComponents(sccs);

        Map<Integer, Integer> map = SCCFinder.mapComponents(sccs);
        List<List<Integer>> dag = SCCFinder.buildCondensation(g, map);

        GraphUtils.startTimer();
        List<Integer> order = TopologicalSorter.sort(dag);
        GraphUtils.endTimer("Topological Sort");

        System.out.println("\n=== Topological Order of Components ===");
        System.out.println(order);

        System.out.println("\n=== Shortest and Longest Paths in DAG ===");
        GraphUtils.startTimer();
        DAGShortestPaths.analyze(g);
        GraphUtils.endTimer("DAG Shortest/Longest Paths");

        List<String> output = new ArrayList<>();
        output.add("Graph: " + g.n + " nodes, " + g.edges.size() + " edges\n");

        output.add("=== Strongly Connected Components ===");
        for (int i = 0; i < sccs.size(); i++)
            output.add("Component " + (i + 1) + ": " + sccs.get(i));

        output.add("\n=== Topological Order ===");
        output.add(order.toString());

        output.add("\n=== Notes ===");
        output.add("Data generated and analyzed automatically.\n");

        saveResults("analysis_result.txt", output);
    }

    private static void saveResults(String filename, List<String> lines) {
        try {
            Path dir = Paths.get("results");
            Files.createDirectories(dir);
            Path filePath = dir.resolve(filename);
            Files.write(filePath, lines);
            System.out.println("\nResults saved to: " + filePath.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }
}
