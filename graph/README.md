# Package `IvanLibrary.graph`

Modular weighted graph package split into five focused classes:

- **`WeightedGraph<T>`** (`GraphADT<T>`): Core directed/undirected weighted graph representation, adjacency matrix view, and ADT facade.
- **`GraphTraversal`**: BFS (`CircularArrayQueue`), iterative DFS (`DynamicArrayStack`), and recursive DFS (`O(V + E)`).
- **`ShortestPathSolver`**: Dijkstra's single-source shortest path backed by `MinPriorityQueue` (`O((V + E) log V)`) with negative-weight guard.
- **`SpanningTreeSolver`**: Prim's MST backed by `MinPriorityQueue` (`O((V + E) log V)`) and Kruskal's MST backed by `MergeSorter` + Union-Find (`O(E log E)`).
- **`GraphAnalyzer`**: Cycle detection (directed & undirected), connected components, and Topological Sort (Kahn's algorithm & 3-color DFS).

---

- **Full Usage Guide & Sample Output:** [docs/GRAPH.md](../docs/GRAPH.md)
- **API Reference:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
- **Run Demo:** `java -cp bin IvanLibrary.demo.GraphDemo`
- [Back to Home](../README.md)