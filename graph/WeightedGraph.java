package IvanLibrary.graph;

import IvanLibrary.adt.GraphADT;
import IvanLibrary.adt.ListADT;
import IvanLibrary.linkedlist.DoublyLinkedList;

/**
 * Core generic Weighted Graph supporting both directed and undirected topologies.
 * Stores vertices in a dynamic indexed array with adjacency lists backed by
 * {@link DoublyLinkedList}. Algorithmic responsibilities are cleanly separated into
 * {@link GraphTraversal}, {@link ShortestPathSolver}, {@link SpanningTreeSolver},
 * and {@link GraphAnalyzer}, while facade methods preserve the {@link GraphADT} contract.
 *
 * @param <T> vertex label type
 */
public class WeightedGraph<T> implements GraphADT<T> {

    private static final int INITIAL_CAPACITY = 16;

    /**
     * Package-private adjacency entry shared with graph algorithm solvers.
     */
    static final class Edge {
        final int toIndex;
        final int weight;

        Edge(int toIndex, int weight) {
            this.toIndex = toIndex;
            this.weight = weight;
        }
    }

    private final boolean directed;
    private Object[] vertices;
    private Object[] adjacencyLists;
    private int vertexCount;
    private int edgeCount;

    /**
     * Constructs an undirected weighted graph.
     */
    public WeightedGraph() {
        this(false);
    }

    /**
     * Constructs a weighted graph in directed or undirected mode.
     *
     * @param directed {@code true} for a directed graph, {@code false} for undirected
     */
    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new Object[INITIAL_CAPACITY];
        this.adjacencyLists = new Object[INITIAL_CAPACITY];
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    @Override
    public boolean addVertex(T vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex cannot be null.");
        }
        if (indexOfVertex(vertex) != -1) {
            return false;
        }
        if (vertexCount == vertices.length) {
            expandCapacity();
        }
        vertices[vertexCount] = vertex;
        adjacencyLists[vertexCount] = new DoublyLinkedList<Edge>();
        vertexCount++;
        return true;
    }

    @Override
    public boolean hasVertex(T vertex) {
        return indexOfVertex(vertex) != -1;
    }

    /**
     * Adds an edge between {@code source} and {@code destination} with the specified weight.
     * Missing endpoints are created automatically. Self-loops and duplicate edges are ignored.
     * Negative weights are accepted by the graph structure (supported by MST algorithms)
     * and guarded at runtime by {@link ShortestPathSolver}.
     */
    @Override
    public boolean addEdge(T source, T destination, int weight) {
        if (source == null || destination == null) {
            throw new IllegalArgumentException("Edge endpoints cannot be null.");
        }
        if (source.equals(destination)) {
            return false;
        }
        addVertex(source);
        addVertex(destination);

        int u = indexOfVertex(source);
        int v = indexOfVertex(destination);
        if (hasEdgeByIndex(u, v)) {
            return false;
        }

        adjList(u).addLast(new Edge(v, weight));
        if (!directed) {
            adjList(v).addLast(new Edge(u, weight));
        }
        edgeCount++;
        return true;
    }

    /**
     * Convenience overload for unweighted edges (assigns unit weight {@code 1}).
     */
    public boolean addEdge(T source, T destination) {
        return addEdge(source, destination, 1);
    }

    @Override
    public boolean hasEdge(T source, T destination) {
        int u = indexOfVertex(source);
        int v = indexOfVertex(destination);
        if (u == -1 || v == -1) {
            return false;
        }
        return hasEdgeByIndex(u, v);
    }

    @Override
    public int getEdgeWeight(T source, T destination) {
        int u = indexOfVertex(source);
        int v = indexOfVertex(destination);
        if (u == -1 || v == -1) {
            return -1;
        }
        DoublyLinkedList<Edge> edges = adjList(u);
        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            if (edge.toIndex == v) {
                return edge.weight;
            }
        }
        return -1;
    }

    public ListADT<T> getVertices() {
        ListADT<T> result = new DoublyLinkedList<>();
        for (int i = 0; i < vertexCount; i++) {
            result.addLast(vertexAt(i));
        }
        return result;
    }

    public ListADT<T> getNeighbors(T vertex) {
        ListADT<T> result = new DoublyLinkedList<>();
        int idx = indexOfVertex(vertex);
        if (idx == -1) {
            return result;
        }
        DoublyLinkedList<Edge> edges = adjList(idx);
        for (int i = 0; i < edges.size(); i++) {
            result.addLast(vertexAt(edges.get(i).toIndex));
        }
        return result;
    }

    @Override
    public int vertexCount() {
        return vertexCount;
    }

    @Override
    public int edgeCount() {
        return edgeCount;
    }

    @Override
    public boolean isDirected() {
        return directed;
    }

    @Override
    public boolean isEmpty() {
        return vertexCount == 0;
    }

    @Override
    public void clear() {
        vertices = new Object[INITIAL_CAPACITY];
        adjacencyLists = new Object[INITIAL_CAPACITY];
        vertexCount = 0;
        edgeCount = 0;
    }

    // ---- GraphADT Facade Delegations ----

    @Override
    public ListADT<T> breadthFirstSearch(T start) {
        return GraphTraversal.breadthFirstSearch(this, start);
    }

    @Override
    public ListADT<T> depthFirstSearch(T start) {
        return GraphTraversal.depthFirstSearch(this, start);
    }

    public String dijkstraDistances(T source) {
        return ShortestPathSolver.dijkstraDistances(this, source);
    }

    @Override
    public String shortestPath(T source, T destination) {
        return ShortestPathSolver.shortestPath(this, source, destination);
    }

    @Override
    public String minimumSpanningTreePrim(T start) {
        return SpanningTreeSolver.prim(this, start);
    }

    @Override
    public String minimumSpanningTreeKruskal() {
        return SpanningTreeSolver.kruskal(this);
    }

    /**
     * Formats the graph as an adjacency matrix ({@code 0} on diagonal, {@code INF} for missing edges).
     */
    public String toAdjacencyMatrixString() {
        if (vertexCount == 0) {
            return "(empty graph)";
        }
        int colWidth = 5;
        for (int i = 0; i < vertexCount; i++) {
            int len = String.valueOf(vertexAt(i)).length() + 2;
            if (len > colWidth) {
                colWidth = len;
            }
        }
        String fmt = "%-" + colWidth + "s";
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(fmt, ""));
        for (int j = 0; j < vertexCount; j++) {
            sb.append(String.format(fmt, vertexAt(j)));
        }
        sb.append("\n");
        for (int i = 0; i < vertexCount; i++) {
            sb.append(String.format(fmt, vertexAt(i)));
            for (int j = 0; j < vertexCount; j++) {
                if (i == j) {
                    sb.append(String.format(fmt, "0"));
                } else {
                    Integer w = findEdgeWeightByIndex(i, j);
                    sb.append(String.format(fmt, w == null ? "INF" : String.valueOf(w)));
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(directed ? "DirectedGraph{\n" : "UndirectedGraph{\n");
        for (int i = 0; i < vertexCount; i++) {
            sb.append("  ").append(vertexAt(i)).append(" -> [");
            DoublyLinkedList<Edge> edges = adjList(i);
            for (int j = 0; j < edges.size(); j++) {
                if (j > 0) {
                    sb.append(", ");
                }
                Edge e = edges.get(j);
                sb.append(vertexAt(e.toIndex)).append("(").append(e.weight).append(")");
            }
            sb.append("]\n");
        }
        return sb.append("}").toString();
    }

    // ---- Package-Private Indexed Accessors for Optimal O(V+E) Solvers ----

    int indexOfVertex(T vertex) {
        if (vertex == null) {
            return -1;
        }
        for (int i = 0; i < vertexCount; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    T vertexAt(int index) {
        return (T) vertices[index];
    }

    @SuppressWarnings("unchecked")
    DoublyLinkedList<Edge> adjList(int index) {
        return (DoublyLinkedList<Edge>) adjacencyLists[index];
    }

    private boolean hasEdgeByIndex(int u, int v) {
        return findEdgeWeightByIndex(u, v) != null;
    }

    private Integer findEdgeWeightByIndex(int u, int v) {
        DoublyLinkedList<Edge> edges = adjList(u);
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            if (e.toIndex == v) {
                return Integer.valueOf(e.weight);
            }
        }
        return null;
    }

    private void expandCapacity() {
        int nextCap = vertices.length * 2;
        Object[] nextVertices = new Object[nextCap];
        Object[] nextAdj = new Object[nextCap];
        System.arraycopy(vertices, 0, nextVertices, 0, vertexCount);
        System.arraycopy(adjacencyLists, 0, nextAdj, 0, vertexCount);
        vertices = nextVertices;
        adjacencyLists = nextAdj;
    }
}
