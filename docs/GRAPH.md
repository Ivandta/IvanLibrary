[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Sorting](SORTING.md) | [Tree](TREE.md) | **[Graph]** | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.graph`

Modular weighted graph package split into five dedicated classes supporting directed/undirected topologies, traversals, priority-queue Dijkstra & Prim, Kruskal's MST, cycle detection, connectivity, and topological sorting.

## Classes Overview

| Class | Responsibility | Internal Reuse & Techniques |
| :--- | :--- | :--- |
| `WeightedGraph<T>` | Core graph structure (`GraphADT<T>`) | Indexed adjacency lists (`DoublyLinkedList`), adjacency matrix formatter (`toAdjacencyMatrixString()`), facade delegating to specialized solvers |
| `GraphTraversal` | Exploration algorithms | BFS (`CircularArrayQueue`), iterative DFS (`DynamicArrayStack`), and recursive DFS |
| `ShortestPathSolver` | Single-source shortest paths | Dijkstra's algorithm backed by `MinPriorityQueue` ($O((V + E) \log V)$), negative-weight guard, stale-entry skipping, path reconstruction |
| `SpanningTreeSolver` | Minimum Spanning Tree (MST) | Prim's algorithm backed by `MinPriorityQueue` ($O((V + E) \log V)$) + Kruskal's algorithm (`MergeSorter` + Union-Find, $O(E \log E)$) |
| `GraphAnalyzer` | Structural analysis & DAG ordering | 3-color & parent-tracking cycle detection, connected components, Kahn's Topological Sort (indegree + `CircularArrayQueue`), and DFS Topological Sort |

## Core API

| Class | Method | Description |
| :--- | :--- | :--- |
| `WeightedGraph<T>` | `WeightedGraph()`, `WeightedGraph(boolean directed)` | Constructs undirected (default) or directed graph |
| `WeightedGraph<T>` | `addVertex(T)`, `addEdge(T, T, int)`, `addEdge(T, T)` | Adds vertices and weighted/unit-weight edges |
| `WeightedGraph<T>` | `toAdjacencyMatrixString()`, `toString()` | Adjacency matrix (`0` diagonal, `INF` missing) and adjacency list views |
| `GraphTraversal` | `breadthFirstSearch(g, start)`, `depthFirstSearch(g, start)`, `depthFirstSearchRecursive(g, start)` | Returns traversal order as `ListADT<T>` |
| `ShortestPathSolver` | `dijkstraDistances(g, src)`, `shortestDistance(g, src, dst)`, `shortestPath(g, src, dst)` | Optimal shortest paths; throws `IllegalArgumentException` on negative edge weights |
| `SpanningTreeSolver` | `prim(g, start)`, `kruskal(g)` | MST for undirected graphs (throws `UnsupportedOperationException` on directed graphs) |
| `GraphAnalyzer` | `hasCycle(g)`, `countConnectedComponents(g)`, `isConnected(g)` | Cycle and connectivity checks |
| `GraphAnalyzer` | `topologicalSort(g)`, `topologicalSortDFS(g)` | Valid topological order for DAGs (throws `IllegalStateException` if cyclic) |

## Complexity Summary

| Algorithm | Time Complexity | Space Complexity |
| :--- | :--- | :--- |
| `GraphTraversal` (BFS / DFS) | $O(V + E)$ | $O(V)$ |
| `ShortestPathSolver` (Dijkstra + `MinPriorityQueue`) | $O((V + E) \log V)$ | $O(V + E)$ |
| `SpanningTreeSolver.prim` (`MinPriorityQueue`) | $O((V + E) \log V)$ | $O(V + E)$ |
| `SpanningTreeSolver.kruskal` (`MergeSorter` + DSU) | $O(E \log E)$ | $O(V + E)$ |
| `GraphAnalyzer` (Cycle, Components, Kahn / DFS TopoSort) | $O(V + E)$ | $O(V)$ |

## Usage Example

```java
import IvanLibrary.graph.GraphAnalyzer;
import IvanLibrary.graph.ShortestPathSolver;
import IvanLibrary.graph.SpanningTreeSolver;
import IvanLibrary.graph.WeightedGraph;

WeightedGraph<String> g = new WeightedGraph<>(false);
g.addEdge("A", "B", 5);
g.addEdge("A", "C", 4);
g.addEdge("B", "C", 3);

System.out.println(ShortestPathSolver.shortestPath(g, "A", "B")); // A -> B (total cost: 5)
System.out.println(SpanningTreeSolver.prim(g, "A"));              // [A-C(4), C-B(3)] (total weight: 7)

WeightedGraph<String> dag = new WeightedGraph<>(true);
dag.addEdge("A", "B");
dag.addEdge("B", "C");
System.out.println(GraphAnalyzer.topologicalSort(dag));           // [A, B, C]
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.GraphDemo
```

### Expected Output

```text
=========================================================
  DEMO: GRAPH MODULE (Modular Solvers & TopoSort)        
=========================================================

--- 1. Undirected Weighted Graph (Classroom A-F Graph) ---
UndirectedGraph{
  A -> [B(5), C(4)]
  B -> [A(5), C(3), D(6), E(7)]
  C -> [A(4), B(3), D(8), E(9)]
  D -> [B(6), C(8), E(4), F(3)]
  E -> [B(7), C(9), D(4), F(5)]
  F -> [D(3), E(5)]
}
Adjacency Matrix:
     A    B    C    D    E    F    
A    0    5    4    INF  INF  INF  
B    5    0    3    6    7    INF  
C    4    3    0    8    9    INF  
D    INF  6    8    0    4    3    
E    INF  7    9    4    0    5    
F    INF  INF  INF  3    5    0    

BFS (A)           : [A, B, C, D, E, F]
DFS Iterative (A) : [A, B, C, D, E, F]
DFS Recursive (A) : [A, B, C, D, E, F]
Dijkstra dists    : {A=0, B=5, C=4, D=11, E=12, F=14}
Shortest A -> F   : A -> B -> D -> F (total cost: 14)
MST (Prim PQ)     : [A-C(4), C-B(3), B-D(6), D-F(3), D-E(4)] (total weight: 20)
MST (Kruskal)     : [B-C(3), D-F(3), A-C(4), D-E(4), B-D(6)] (total weight: 20)
Has cycle?        : true
Is connected?     : true

--- 2. Directed Acyclic Graph & Topological Sort ---
DAG hasCycle?     : false
TopoSort (Kahn)   : [Programming, DiscreteMath, DataStructures, Algorithms, AI]
TopoSort (DFS)    : [DiscreteMath, Programming, DataStructures, Algorithms, AI]

--- 3. Dijkstra Negative-Weight Guard ---
Guard caught      : Dijkstra's algorithm does not support negative edge weights: S -> T (-5)
```

---

Prev: [Tree](TREE.md) | Next: [API Reference](API_REFERENCE.md)
