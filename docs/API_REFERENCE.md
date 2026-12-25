
---

# IvanLibrary API Reference

Complete reference for public interfaces, exceptions, concrete implementations, and utilities in `IvanLibrary`.

---

## Package `IvanLibrary.exceptions`

- **`EmptyCollectionException(String collectionName)`** *(RuntimeException)* — Thrown on invalid access/removal from an empty structure.
- **`ElementNotFoundException(String message)`** *(RuntimeException)* — Thrown when a requested element is absent.

---

## Package `IvanLibrary.adt`

### `ListADT<T>`
- `void addFirst(T)` / `void addLast(T)` / `void addAt(int, T)`
- `T removeFirst()` / `T removeLast()` / `T removeAt(int)` / `boolean remove(T)`
- `T get(int)` / `T set(int, T)` / `int indexOf(T)` / `boolean contains(T)`
- `int size()` / `boolean isEmpty()` / `void clear()`

### `StackADT<T>`
- `void push(T)` / `T pop()` / `T peek()`
- `int size()` / `boolean isEmpty()` / `void clear()`

### `QueueADT<T>`
- `void enqueue(T)` / `T dequeue()` / `T front()`
- `int size()` / `boolean isEmpty()` / `void clear()`

### `TreeADT<T extends Comparable<T>>`
- `boolean insert(T)` / `boolean contains(T)` / `boolean delete(T)`
- `T findMin()` / `T findMax()` / `int height()`
- `boolean isFull()` / `boolean isComplete()`
- `ListADT<T> inOrder()` / `preOrder()` / `postOrder()` / `levelOrder()`
- `int size()` / `boolean isEmpty()` / `void clear()`

### `GraphADT<T>`
- `boolean addVertex(T)` / `boolean hasVertex(T)`
- `boolean addEdge(T, T, int)` / `boolean hasEdge(T, T)` / `int getEdgeWeight(T, T)`
- `int vertexCount()` / `int edgeCount()` / `boolean isDirected()` / `boolean isEmpty()` / `void clear()`
- `ListADT<T> breadthFirstSearch(T)` / `ListADT<T> depthFirstSearch(T)`
- `String shortestPath(T, T)`
- `String minimumSpanningTreePrim(T)` / `String minimumSpanningTreeKruskal()`

### `Sorter<T extends Comparable<T>>`
- `SortMetrics sort(T[] data)` / `String getAlgorithmName()`

---

## Concrete Implementations & Utilities

- **`IvanLibrary.linkedlist`**: `SinglyLinkedList<T>`, `DoublyLinkedList<T>`, `CircularLinkedList<T>` (`rotate()`, `reverse()`).
- **`IvanLibrary.stack`**: `DynamicArrayStack<T>`, `LinkedStack<T>`, `ExpressionConverter` (`isBalancedParentheses`, `infixToPostfix`, `evaluatePostfix`).
- **`IvanLibrary.queue`**: `CircularArrayQueue<T>`, `LinkedQueue<T>`, `DoublyLinkedQueue<T>`, `MinPriorityQueue<T>`, `PalindromeChecker` (`isPalindrome`, `isPalindromeNormalized`).
- **`IvanLibrary.sorting`**: `BubbleSorter`, `SelectionSorter`, `InsertionSorter`, `ShellSorter`, `MergeSorter`, `QuickSorter`, `SortMetrics`.
- **`IvanLibrary.tree`**: `BinarySearchTree<T>` (`isFull`, `isComplete`, `isPerfect`, `toPrettyString`), `BinaryTree<T>` (`Node<T>`, `insertLevelOrder`, `isFull`, `isComplete`, 4 traversals), `BinaryHeap<T>` (Min/Max heap, `buildFrom`).
- **`IvanLibrary.graph`**:
  - `WeightedGraph<T>`: core directed/undirected structure, `addEdge(T, T)`, `getVertices()`, `getNeighbors(T)`, `dijkstraDistances(T)`, `toAdjacencyMatrixString()`, `GraphADT` facade.
  - `GraphTraversal`: `breadthFirstSearch`, `depthFirstSearch`, `depthFirstSearchRecursive`.
  - `ShortestPathSolver`: `dijkstraDistances`, `shortestDistance`, `shortestPath` (priority-queue Dijkstra with negative-weight guard).
  - `SpanningTreeSolver`: `prim` (priority-queue MST), `kruskal` (`MergeSorter` + Union-Find MST).
  - `GraphAnalyzer`: `hasCycle`, `countConnectedComponents`, `isConnected`, `topologicalSort` (Kahn), `topologicalSortDFS`.

[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Sorting](SORTING.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[API Reference]** | [Technical Report](../Technical_Report.pdf)