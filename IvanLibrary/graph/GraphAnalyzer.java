package IvanLibrary.graph;

import IvanLibrary.adt.ListADT;
import IvanLibrary.adt.QueueADT;
import IvanLibrary.adt.StackADT;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.CircularArrayQueue;
import IvanLibrary.stack.DynamicArrayStack;

/**
 * Structural analysis and dependency-ordering algorithms for {@link WeightedGraph}:
 * <ul>
 *   <li>Cycle detection (3-color DFS for directed, parent-tracking DFS for undirected)</li>
 *   <li>Connected component analysis for undirected graphs</li>
 *   <li>Topological sorting for DAGs via Kahn's algorithm (BFS/indegree) and 3-color DFS</li>
 * </ul>
 */
public final class GraphAnalyzer {

    private static final int WHITE = 0;
    private static final int GRAY = 1;
    private static final int BLACK = 2;

    private GraphAnalyzer() {
        // Utility class
    }

    /**
     * Detects whether the given graph contains at least one cycle in O(V + E) time.
     */
    public static <T> boolean hasCycle(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        int n = graph.vertexCount();
        if (n == 0) {
            return false;
        }

        if (graph.isDirected()) {
            int[] color = new int[n];
            for (int i = 0; i < n; i++) {
                if (color[i] == WHITE && dfsDirectedCycle(graph, i, color)) {
                    return true;
                }
            }
            return false;
        } else {
            boolean[] visited = new boolean[n];
            for (int i = 0; i < n; i++) {
                if (!visited[i] && dfsUndirectedCycle(graph, i, -1, visited)) {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * Counts the number of connected components in an undirected graph in O(V + E) time.
     */
    public static <T> int countConnectedComponents(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (graph.isDirected()) {
            throw new UnsupportedOperationException("Connected component count requires an undirected graph.");
        }
        int n = graph.vertexCount();
        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                markComponentBFS(graph, i, visited);
            }
        }
        return components;
    }

    /**
     * Returns {@code true} if an undirected graph is connected (at most one component).
     */
    public static <T> boolean isConnected(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (graph.isEmpty()) {
            return true;
        }
        return countConnectedComponents(graph) == 1;
    }

    /**
     * Computes a valid topological ordering of a Directed Acyclic Graph (DAG) using
     * Kahn's algorithm (in-degree tracking + {@link CircularArrayQueue}) in O(V + E) time.
     *
     * @param graph a directed acyclic graph
     * @param <T>   vertex label type
     * @return list of vertices in valid topological order
     * @throws UnsupportedOperationException if the graph is undirected
     * @throws IllegalStateException         if the graph contains a cycle
     */
    public static <T> ListADT<T> topologicalSort(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (!graph.isDirected()) {
            throw new UnsupportedOperationException("Topological sort requires a directed graph.");
        }

        int n = graph.vertexCount();
        int[] inDegree = new int[n];
        for (int u = 0; u < n; u++) {
            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                inDegree[neighbors.get(i).toIndex]++;
            }
        }

        QueueADT<Integer> zeroInDegree = new CircularArrayQueue<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                zeroInDegree.enqueue(i);
            }
        }

        ListADT<T> order = new DoublyLinkedList<>();
        while (!zeroInDegree.isEmpty()) {
            int u = zeroInDegree.dequeue();
            order.addLast(graph.vertexAt(u));

            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                int v = neighbors.get(i).toIndex;
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    zeroInDegree.enqueue(v);
                }
            }
        }

        if (order.size() != n) {
            throw new IllegalStateException("Topological sort failed: graph contains a cycle.");
        }
        return order;
    }

    /**
     * Computes a valid topological ordering of a Directed Acyclic Graph (DAG) using
     * 3-color DFS finishing order (reversed via {@link DynamicArrayStack}) in O(V + E) time.
     *
     * @param graph a directed acyclic graph
     * @param <T>   vertex label type
     * @return list of vertices in valid topological order
     * @throws UnsupportedOperationException if the graph is undirected
     * @throws IllegalStateException         if the graph contains a cycle
     */
    public static <T> ListADT<T> topologicalSortDFS(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (!graph.isDirected()) {
            throw new UnsupportedOperationException("Topological sort requires a directed graph.");
        }

        int n = graph.vertexCount();
        int[] color = new int[n];
        StackADT<T> finished = new DynamicArrayStack<>();

        for (int i = 0; i < n; i++) {
            if (color[i] == WHITE) {
                dfsTopo(graph, i, color, finished);
            }
        }

        ListADT<T> order = new DoublyLinkedList<>();
        while (!finished.isEmpty()) {
            order.addLast(finished.pop());
        }
        return order;
    }

    private static <T> void dfsTopo(WeightedGraph<T> graph, int u, int[] color, StackADT<T> finished) {
        color[u] = GRAY;
        DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
        for (int i = 0; i < neighbors.size(); i++) {
            int v = neighbors.get(i).toIndex;
            if (color[v] == GRAY) {
                throw new IllegalStateException("Topological sort failed: graph contains a cycle.");
            }
            if (color[v] == WHITE) {
                dfsTopo(graph, v, color, finished);
            }
        }
        color[u] = BLACK;
        finished.push(graph.vertexAt(u));
    }

    private static <T> void markComponentBFS(WeightedGraph<T> graph, int startIdx, boolean[] visited) {
        QueueADT<Integer> queue = new CircularArrayQueue<>();
        visited[startIdx] = true;
        queue.enqueue(startIdx);
        while (!queue.isEmpty()) {
            int u = queue.dequeue();
            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                int v = neighbors.get(i).toIndex;
                if (!visited[v]) {
                    visited[v] = true;
                    queue.enqueue(v);
                }
            }
        }
    }

    private static <T> boolean dfsDirectedCycle(WeightedGraph<T> graph, int u, int[] color) {
        color[u] = GRAY;
        DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
        for (int i = 0; i < neighbors.size(); i++) {
            int v = neighbors.get(i).toIndex;
            if (color[v] == GRAY) {
                return true;
            }
            if (color[v] == WHITE && dfsDirectedCycle(graph, v, color)) {
                return true;
            }
        }
        color[u] = BLACK;
        return false;
    }

    private static <T> boolean dfsUndirectedCycle(WeightedGraph<T> graph, int u, int parent, boolean[] visited) {
        visited[u] = true;
        DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
        for (int i = 0; i < neighbors.size(); i++) {
            int v = neighbors.get(i).toIndex;
            if (!visited[v]) {
                if (dfsUndirectedCycle(graph, v, u, visited)) {
                    return true;
                }
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }
}
