package IvanLibrary.graph;

import IvanLibrary.adt.StackADT;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.MinPriorityQueue;
import IvanLibrary.stack.DynamicArrayStack;

/**
 * Single-source shortest path solver implementing Dijkstra's algorithm backed by
 * {@link MinPriorityQueue} in O((V + E) log V) time.
 * Enforces non-negative edge weights and skips stale priority-queue entries.
 */
public final class ShortestPathSolver {

    private static final class DistEntry implements Comparable<DistEntry> {
        final int vertexIndex;
        final int distance;

        DistEntry(int vertexIndex, int distance) {
            this.vertexIndex = vertexIndex;
            this.distance = distance;
        }

        @Override
        public int compareTo(DistEntry other) {
            int cmp = Integer.compare(this.distance, other.distance);
            return cmp != 0 ? cmp : Integer.compare(this.vertexIndex, other.vertexIndex);
        }
    }

    private ShortestPathSolver() {
        // Utility class
    }

    /**
     * Computes shortest distances from {@code source} to all vertices in {@code graph}.
     */
    public static <T> String dijkstraDistances(WeightedGraph<T> graph, T source) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        int srcIdx = graph.indexOfVertex(source);
        if (srcIdx == -1) {
            return "{}";
        }
        int n = graph.vertexCount();
        int[] dist = new int[n];
        int[] prev = new int[n];
        runDijkstra(graph, srcIdx, dist, prev);

        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(graph.vertexAt(i)).append("=");
            sb.append(dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]);
        }
        return sb.append("}").toString();
    }

    /**
     * Returns the numeric shortest path cost from {@code source} to {@code destination},
     * or {@code -1} if unreachable or either vertex is absent.
     */
    public static <T> int shortestDistance(WeightedGraph<T> graph, T source, T destination) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        int srcIdx = graph.indexOfVertex(source);
        int dstIdx = graph.indexOfVertex(destination);
        if (srcIdx == -1 || dstIdx == -1) {
            return -1;
        }
        int n = graph.vertexCount();
        int[] dist = new int[n];
        int[] prev = new int[n];
        runDijkstra(graph, srcIdx, dist, prev);
        return dist[dstIdx] == Integer.MAX_VALUE ? -1 : dist[dstIdx];
    }

    /**
     * Computes and formats the shortest path and total cost from {@code source} to {@code destination}.
     */
    public static <T> String shortestPath(WeightedGraph<T> graph, T source, T destination) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        int srcIdx = graph.indexOfVertex(source);
        int dstIdx = graph.indexOfVertex(destination);
        if (srcIdx == -1 || dstIdx == -1) {
            return "No path found";
        }
        int n = graph.vertexCount();
        int[] dist = new int[n];
        int[] prev = new int[n];
        runDijkstra(graph, srcIdx, dist, prev);

        if (dist[dstIdx] == Integer.MAX_VALUE) {
            return "No path found";
        }

        StackADT<T> pathStack = new DynamicArrayStack<>();
        int cursor = dstIdx;
        while (cursor != -1) {
            pathStack.push(graph.vertexAt(cursor));
            cursor = prev[cursor];
        }

        StringBuilder sb = new StringBuilder();
        while (!pathStack.isEmpty()) {
            sb.append(pathStack.pop());
            if (!pathStack.isEmpty()) {
                sb.append(" -> ");
            }
        }
        return sb.append(" (total cost: ").append(dist[dstIdx]).append(")").toString();
    }

    private static <T> void runDijkstra(WeightedGraph<T> graph, int srcIdx, int[] dist, int[] prev) {
        int n = graph.vertexCount();
        validateNonNegativeWeights(graph);

        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
        dist[srcIdx] = 0;

        MinPriorityQueue<DistEntry> pq = new MinPriorityQueue<>();
        pq.enqueue(new DistEntry(srcIdx, 0));

        while (!pq.isEmpty()) {
            DistEntry current = pq.dequeue();
            int u = current.vertexIndex;
            if (current.distance > dist[u]) {
                continue; // Skip stale priority-queue entry
            }

            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                WeightedGraph.Edge edge = neighbors.get(i);
                int v = edge.toIndex;
                long candidate = (long) dist[u] + edge.weight;
                if (candidate < dist[v]) {
                    dist[v] = (int) candidate;
                    prev[v] = u;
                    pq.enqueue(new DistEntry(v, dist[v]));
                }
            }
        }
    }

    private static <T> void validateNonNegativeWeights(WeightedGraph<T> graph) {
        int n = graph.vertexCount();
        for (int u = 0; u < n; u++) {
            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                WeightedGraph.Edge e = neighbors.get(i);
                if (e.weight < 0) {
                    throw new IllegalArgumentException(
                        "Dijkstra's algorithm does not support negative edge weights: "
                        + graph.vertexAt(u) + " -> " + graph.vertexAt(e.toIndex)
                        + " (" + e.weight + ")"
                    );
                }
            }
        }
    }
}
