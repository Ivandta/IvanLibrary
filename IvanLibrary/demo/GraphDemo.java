package IvanLibrary.demo;

import IvanLibrary.graph.GraphAnalyzer;
import IvanLibrary.graph.GraphTraversal;
import IvanLibrary.graph.ShortestPathSolver;
import IvanLibrary.graph.SpanningTreeSolver;
import IvanLibrary.graph.WeightedGraph;

/**
 * Standalone demonstration for the IvanLibrary.graph module.
 */
public class GraphDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: GRAPH MODULE (Modular Solvers & TopoSort)        ");
        System.out.println("=========================================================");

        System.out.println("\n--- 1. Undirected Weighted Graph (Classroom A-F Graph) ---");
        WeightedGraph<String> g = new WeightedGraph<>(false);
        g.addEdge("A", "B", 5);
        g.addEdge("A", "C", 4);
        g.addEdge("B", "C", 3);
        g.addEdge("B", "D", 6);
        g.addEdge("B", "E", 7);
        g.addEdge("C", "D", 8);
        g.addEdge("C", "E", 9);
        g.addEdge("D", "E", 4);
        g.addEdge("D", "F", 3);
        g.addEdge("E", "F", 5);

        System.out.println(g);
        System.out.println("Adjacency Matrix:\n" + g.toAdjacencyMatrixString());
        System.out.println("BFS (A)           : " + GraphTraversal.breadthFirstSearch(g, "A"));
        System.out.println("DFS Iterative (A) : " + GraphTraversal.depthFirstSearch(g, "A"));
        System.out.println("DFS Recursive (A) : " + GraphTraversal.depthFirstSearchRecursive(g, "A"));
        System.out.println("Dijkstra dists    : " + ShortestPathSolver.dijkstraDistances(g, "A"));
        System.out.println("Shortest A -> F   : " + ShortestPathSolver.shortestPath(g, "A", "F"));
        System.out.println("MST (Prim PQ)     : " + SpanningTreeSolver.prim(g, "A"));
        System.out.println("MST (Kruskal)     : " + SpanningTreeSolver.kruskal(g));
        System.out.println("Has cycle?        : " + GraphAnalyzer.hasCycle(g));
        System.out.println("Is connected?     : " + GraphAnalyzer.isConnected(g));

        System.out.println("\n--- 2. Directed Acyclic Graph & Topological Sort ---");
        WeightedGraph<String> courses = new WeightedGraph<>(true);
        courses.addEdge("Programming", "DataStructures");
        courses.addEdge("DiscreteMath", "Algorithms");
        courses.addEdge("DataStructures", "Algorithms");
        courses.addEdge("Algorithms", "AI");
        System.out.println("DAG hasCycle?     : " + GraphAnalyzer.hasCycle(courses));
        System.out.println("TopoSort (Kahn)   : " + GraphAnalyzer.topologicalSort(courses));
        System.out.println("TopoSort (DFS)    : " + GraphAnalyzer.topologicalSortDFS(courses));

        System.out.println("\n--- 3. Dijkstra Negative-Weight Guard ---");
        WeightedGraph<String> negGraph = new WeightedGraph<>(true);
        negGraph.addEdge("S", "T", -5);
        try {
            ShortestPathSolver.shortestPath(negGraph, "S", "T");
        } catch (IllegalArgumentException ex) {
            System.out.println("Guard caught      : " + ex.getMessage());
        }
    }
}
