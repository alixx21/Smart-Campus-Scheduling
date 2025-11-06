import org.example.graph.*;
import org.example.graph.scc.*;
import org.example.graph.topo.*;
import org.example.graph.dagsp.*;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;


public class GraphAlgorithmsTest {

    @Test
    public void testSCCFinder() throws Exception {
        Graph g = new Graph("data/small_1.json");
        List<List<Integer>> sccs = SCCFinder.findSCCs(g);
        assertTrue(sccs.size() >= 1, "SCC list should not be empty");
    }

    @Test
    public void testTopologicalOrder() throws Exception {
        Graph g = new Graph("data/small_2.json");
        List<List<Integer>> sccs = SCCFinder.findSCCs(g);
        Map<Integer, Integer> map = SCCFinder.mapComponents(sccs);
        List<List<Integer>> dag = SCCFinder.buildCondensation(g, map);
        List<Integer> order = org.example.graph.topo.TopologicalSorter.sort(dag);
        assertEquals(new HashSet<>(order).size(), order.size(), "Topo order must have unique elements");
    }

    @Test
    public void testShortestAndLongestPaths() throws Exception {
        Graph g = new Graph("data/small_3.json");
        DAGShortestPaths.analyze(g);
    }
}
