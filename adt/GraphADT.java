package IvanLibrary.adt;

/**
 * Abstract Data Type contract for a weighted graph supporting traversal,
 * shortest path, and minimum spanning tree operations.
 *
 * @param <T> the type of vertex labels
 */
public interface GraphADT<T> {

    boolean addVertex(T vertex);

    boolean hasVertex(T vertex);

    boolean addEdge(T source, T destination, int weight);

    boolean hasEdge(T source, T destination);

    int getEdgeWeight(T source, T destination);

    int vertexCount();

    int edgeCount();

    boolean isDirected();

    boolean isEmpty();

    void clear();

    ListADT<T> breadthFirstSearch(T start);

    ListADT<T> depthFirstSearch(T start);

    String shortestPath(T source, T destination);

    String minimumSpanningTreePrim(T start);

    String minimumSpanningTreeKruskal();
}
