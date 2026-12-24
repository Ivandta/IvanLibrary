package IvanLibrary.graph;

import IvanLibrary.adt.ListADT;
import IvanLibrary.adt.QueueADT;
import IvanLibrary.adt.StackADT;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.CircularArrayQueue;
import IvanLibrary.stack.DynamicArrayStack;

/**
 * Graph traversal algorithms operating on {@link WeightedGraph}:
 * <ul>
 *   <li>Breadth-First Search (BFS) using {@link CircularArrayQueue}</li>
 *   <li>Iterative Depth-First Search (DFS) using {@link DynamicArrayStack}</li>
 *   <li>Recursive Depth-First Search (DFS)</li>
 * </ul>
 */
public final class GraphTraversal {

    private GraphTraversal() {
        // Utility class
    }

    /**
     * Explores reachable vertices level by level from {@code start} in O(V + E) time.
     */
    public static <T> ListADT<T> breadthFirstSearch(WeightedGraph<T> graph, T start) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        ListADT<T> order = new DoublyLinkedList<>();
        int startIdx = graph.indexOfVertex(start);
        if (startIdx == -1) {
            return order;
        }

        boolean[] visited = new boolean[graph.vertexCount()];
        QueueADT<Integer> queue = new CircularArrayQueue<>();
        visited[startIdx] = true;
        queue.enqueue(startIdx);

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            order.addLast(graph.vertexAt(current));

            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(current);
            for (int i = 0; i < neighbors.size(); i++) {
                int next = neighbors.get(i).toIndex;
                if (!visited[next]) {
                    visited[next] = true;
                    queue.enqueue(next);
                }
            }
        }
        return order;
    }

    /**
     * Performs an iterative Depth-First Search using {@link DynamicArrayStack} in O(V + E) time.
     */
    public static <T> ListADT<T> depthFirstSearch(WeightedGraph<T> graph, T start) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        ListADT<T> order = new DoublyLinkedList<>();
        int startIdx = graph.indexOfVertex(start);
        if (startIdx == -1) {
            return order;
        }

        boolean[] visited = new boolean[graph.vertexCount()];
        StackADT<Integer> stack = new DynamicArrayStack<>();
        stack.push(startIdx);

        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (visited[current]) {
                continue;
            }
            visited[current] = true;
            order.addLast(graph.vertexAt(current));

            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(current);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int next = neighbors.get(i).toIndex;
                if (!visited[next]) {
                    stack.push(next);
                }
            }
        }
        return order;
    }

    /**
     * Performs a recursive Depth-First Search from {@code start} in O(V + E) time.
     */
    public static <T> ListADT<T> depthFirstSearchRecursive(WeightedGraph<T> graph, T start) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        ListADT<T> order = new DoublyLinkedList<>();
        int startIdx = graph.indexOfVertex(start);
        if (startIdx == -1) {
            return order;
        }
        boolean[] visited = new boolean[graph.vertexCount()];
        dfsRec(graph, startIdx, visited, order);
        return order;
    }

    private static <T> void dfsRec(WeightedGraph<T> graph, int u, boolean[] visited, ListADT<T> order) {
        visited[u] = true;
        order.addLast(graph.vertexAt(u));
        DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
        for (int i = 0; i < neighbors.size(); i++) {
            int v = neighbors.get(i).toIndex;
            if (!visited[v]) {
                dfsRec(graph, v, visited, order);
            }
        }
    }
}
