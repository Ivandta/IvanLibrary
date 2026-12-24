package IvanLibrary.graph;

import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.MinPriorityQueue;
import IvanLibrary.sorting.MergeSorter;

/**
 * Minimum Spanning Tree (MST) algorithms for undirected {@link WeightedGraph} instances:
 * <ul>
 *   <li>Prim's algorithm backed by {@link MinPriorityQueue} in O((V + E) log V) time</li>
 *   <li>Kruskal's algorithm backed by {@link MergeSorter} and path-compressed Union-Find in O(E log E) time</li>
 * </ul>
 */
public final class SpanningTreeSolver {

    private static final class PrimEntry implements Comparable<PrimEntry> {
        final int vertexIndex;
        final int parentIndex;
        final int weight;

        PrimEntry(int vertexIndex, int parentIndex, int weight) {
            this.vertexIndex = vertexIndex;
            this.parentIndex = parentIndex;
            this.weight = weight;
        }

        @Override
        public int compareTo(PrimEntry other) {
            int cmp = Integer.compare(this.weight, other.weight);
            return cmp != 0 ? cmp : Integer.compare(this.vertexIndex, other.vertexIndex);
        }
    }

    private static final class WeightedEdge implements Comparable<WeightedEdge> {
        final int fromIndex;
        final int toIndex;
        final int weight;

        WeightedEdge(int fromIndex, int toIndex, int weight) {
            this.fromIndex = fromIndex;
            this.toIndex = toIndex;
            this.weight = weight;
        }

        @Override
        public int compareTo(WeightedEdge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    /**
     * Disjoint-Set (Union-Find) structure with path compression and union by rank.
     */
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int size) {
            this.parent = new int[size];
            this.rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    private SpanningTreeSolver() {
        // Utility class
    }

    /**
     * Computes a Minimum Spanning Tree starting from {@code start} using Prim's algorithm
     * with {@link MinPriorityQueue} in O((V + E) log V) time.
     */
    public static <T> String prim(WeightedGraph<T> graph, T start) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (graph.isDirected()) {
            throw new UnsupportedOperationException("Prim's MST requires an undirected graph.");
        }
        int startIdx = graph.indexOfVertex(start);
        if (startIdx == -1) {
            return "[] (total weight: 0)";
        }

        int n = graph.vertexCount();
        boolean[] inMst = new boolean[n];
        int[] bestKey = new int[n];
        for (int i = 0; i < n; i++) {
            bestKey[i] = Integer.MAX_VALUE;
        }
        bestKey[startIdx] = 0;

        MinPriorityQueue<PrimEntry> pq = new MinPriorityQueue<>();
        pq.enqueue(new PrimEntry(startIdx, -1, 0));

        StringBuilder sb = new StringBuilder("[");
        int totalWeight = 0;
        int addedEdges = 0;

        while (!pq.isEmpty()) {
            PrimEntry current = pq.dequeue();
            int u = current.vertexIndex;
            if (inMst[u]) {
                continue;
            }
            inMst[u] = true;

            if (current.parentIndex != -1) {
                if (addedEdges > 0) {
                    sb.append(", ");
                }
                sb.append(graph.vertexAt(current.parentIndex))
                  .append("-")
                  .append(graph.vertexAt(u))
                  .append("(")
                  .append(current.weight)
                  .append(")");
                totalWeight += current.weight;
                addedEdges++;
            }

            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                WeightedGraph.Edge edge = neighbors.get(i);
                int v = edge.toIndex;
                if (!inMst[v] && edge.weight < bestKey[v]) {
                    bestKey[v] = edge.weight;
                    pq.enqueue(new PrimEntry(v, u, edge.weight));
                }
            }
        }
        return sb.append("] (total weight: ").append(totalWeight).append(")").toString();
    }

    /**
     * Computes a Minimum Spanning Tree (or spanning forest if disconnected) using Kruskal's
     * algorithm with {@link MergeSorter} and Union-Find in O(E log E) time.
     */
    public static <T> String kruskal(WeightedGraph<T> graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (graph.isDirected()) {
            throw new UnsupportedOperationException("Kruskal's MST requires an undirected graph.");
        }
        int n = graph.vertexCount();
        int m = graph.edgeCount();
        if (m == 0) {
            return "[] (total weight: 0)";
        }

        // Collect unique undirected edges (u < v)
        WeightedEdge[] allEdges = new WeightedEdge[m];
        int pos = 0;
        for (int u = 0; u < n; u++) {
            DoublyLinkedList<WeightedGraph.Edge> neighbors = graph.adjList(u);
            for (int i = 0; i < neighbors.size(); i++) {
                WeightedGraph.Edge edge = neighbors.get(i);
                if (u < edge.toIndex) {
                    allEdges[pos++] = new WeightedEdge(u, edge.toIndex, edge.weight);
                }
            }
        }

        new MergeSorter<WeightedEdge>().sort(allEdges);

        DisjointSet dsu = new DisjointSet(n);
        StringBuilder sb = new StringBuilder("[");
        int totalWeight = 0;
        int selected = 0;

        for (int i = 0; i < allEdges.length; i++) {
            WeightedEdge e = allEdges[i];
            if (dsu.union(e.fromIndex, e.toIndex)) {
                if (selected > 0) {
                    sb.append(", ");
                }
                sb.append(graph.vertexAt(e.fromIndex))
                  .append("-")
                  .append(graph.vertexAt(e.toIndex))
                  .append("(")
                  .append(e.weight)
                  .append(")");
                totalWeight += e.weight;
                selected++;
                if (selected == n - 1) {
                    break;
                }
            }
        }
        return sb.append("] (total weight: ").append(totalWeight).append(")").toString();
    }
}
