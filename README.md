# IvanLibrary — Java Data Structures & Algorithms Library

**IvanLibrary** is a lightweight, zero-dependency Java library implementing core Abstract Data Types (ADTs), data structures, and classical algorithms entirely from scratch without relying on the Java Collections Framework (`java.util.*`).

Developed as the Final Project for the **Data Structures & Algorithms** course at **Universitas Mataram**.

- **Author:** Mohammad Ivan Andita
- **Student ID (NIM):** F1D02510076
- **Language:** Java (JDK 11+ compatible)
- **External Dependencies:** None (Pure Java)

---

## Key Design Highlights

1. **Contract-First ADT Design (`IvanLibrary.adt`)**: Every data structure implements a formal generic interface (`ListADT`, `StackADT`, `QueueADT`, `TreeADT`, `GraphADT`, `Sorter`), with interchangeable array-backed and linked-node-backed implementations.
2. **Internal Modularity & Reuse**: Higher-level modules compose lower-level structures from this library:
   - `DoublyLinkedQueue` composes `DoublyLinkedList`.
   - `MinPriorityQueue` delegates ordering to `BinaryHeap`.
   - `PalindromeChecker` pairs `DynamicArrayStack` and `CircularArrayQueue`.
   - `ExpressionConverter` uses `DynamicArrayStack` and `LinkedStack` for bracket matching, Shunting-Yard conversion, and postfix evaluation.
   - `BinarySearchTree` & `BinaryTree` use `CircularArrayQueue` for level-order traversal and completeness verification.
   - `IvanLibrary.graph` separates storage (`WeightedGraph`) from modular solvers (`GraphTraversal`, `ShortestPathSolver`, `SpanningTreeSolver`, `GraphAnalyzer`), reusing `CircularArrayQueue`, `DynamicArrayStack`, `MinPriorityQueue`, and `MergeSorter`.
3. **Built-in Instrumentation & Verification**: Sorting algorithms return `SortMetrics`, and `IvanLibrary.test.TestRunner` runs an automated **198-assertion** unit test suite across 13 suites plus an $n = 1{,}000$ sorting benchmark with zero external dependencies.

---

## Repository Structure

```text
IvanLibrary/
├── .gitignore
├── README.md
├── Attendance_Report_MIMSE_2026.pdf # MIMSE 2026 attendance & participation report
├── Technical_Report.pdf             # Final Project technical report & API documentation
├── adt/                             # Abstract Data Type interfaces
│   ├── ListADT.java
│   ├── StackADT.java
│   ├── QueueADT.java
│   ├── TreeADT.java
│   ├── GraphADT.java
│   ├── Sorter.java
│   └── README.md
├── exceptions/                      # Custom domain exceptions
│   ├── EmptyCollectionException.java
│   ├── ElementNotFoundException.java
│   └── README.md
├── linkedlist/                      # Singly, Doubly & Circular Linked Lists
│   ├── SinglyLinkedList.java
│   ├── DoublyLinkedList.java
│   ├── CircularLinkedList.java
│   └── README.md
├── stack/                           # Array/Linked Stacks & Expression Utility
│   ├── DynamicArrayStack.java
│   ├── LinkedStack.java
│   ├── ExpressionConverter.java
│   └── README.md
├── queue/                           # Circular, Linked, Doubly, Priority & Palindrome
│   ├── CircularArrayQueue.java
│   ├── LinkedQueue.java
│   ├── DoublyLinkedQueue.java
│   ├── MinPriorityQueue.java
│   ├── PalindromeChecker.java
│   └── README.md
├── sorting/                         # 6 Generic Sorters + Metrics Instrumentation
│   ├── SortMetrics.java
│   ├── BubbleSorter.java
│   ├── SelectionSorter.java
│   ├── InsertionSorter.java
│   ├── ShellSorter.java
│   ├── MergeSorter.java
│   ├── QuickSorter.java
│   └── README.md
├── tree/                            # BST, General BinaryTree & BinaryHeap
│   ├── BinarySearchTree.java
│   ├── BinaryTree.java
│   ├── BinaryHeap.java
│   └── README.md
├── graph/                           # Modular Weighted Graph & Solvers
│   ├── WeightedGraph.java
│   ├── GraphTraversal.java
│   ├── ShortestPathSolver.java
│   ├── SpanningTreeSolver.java
│   ├── GraphAnalyzer.java
│   └── README.md
├── demo/                            # Standalone demo per module + all-in-one launcher
│   ├── LinkedListDemo.java
│   ├── StackDemo.java
│   ├── QueueDemo.java
│   ├── SortingDemo.java
│   ├── TreeDemo.java
│   ├── GraphDemo.java
│   ├── LibraryDemo.java
│   └── README.md
├── test/                            # Automated unit tests & benchmark runner
│   ├── TestRunner.java
│   └── README.md
└── docs/                            # Per-module usage guides & API reference
    ├── API_REFERENCE.md
    ├── LINKED_LIST.md
    ├── STACK.md
    ├── QUEUE.md
    ├── SORTING.md
    ├── TREE.md
    └── GRAPH.md
```

---

## Covered Course Topics & Documentation

| Topic | Package | Implementations | Usage Guide | Standalone Demo |
| :--- | :--- | :--- | :--- | :--- |
| **Linked List** | `IvanLibrary.linkedlist` | `SinglyLinkedList`, `DoublyLinkedList`, `CircularLinkedList` | [LINKED_LIST.md](docs/LINKED_LIST.md) | `IvanLibrary.demo.LinkedListDemo` |
| **Stack** | `IvanLibrary.stack` | `DynamicArrayStack`, `LinkedStack`, `ExpressionConverter` | [STACK.md](docs/STACK.md) | `IvanLibrary.demo.StackDemo` |
| **Queue** | `IvanLibrary.queue` | `CircularArrayQueue`, `LinkedQueue`, `DoublyLinkedQueue`, `MinPriorityQueue`, `PalindromeChecker` | [QUEUE.md](docs/QUEUE.md) | `IvanLibrary.demo.QueueDemo` |
| **Sorting** | `IvanLibrary.sorting` | 6 `Sorter<T>` classes + `SortMetrics` | [SORTING.md](docs/SORTING.md) | `IvanLibrary.demo.SortingDemo` |
| **Tree** | `IvanLibrary.tree` | `BinarySearchTree`, `BinaryTree`, `BinaryHeap` | [TREE.md](docs/TREE.md) | `IvanLibrary.demo.TreeDemo` |
| **Graph** | `IvanLibrary.graph` | `WeightedGraph`, `GraphTraversal`, `ShortestPathSolver`, `SpanningTreeSolver`, `GraphAnalyzer` | [GRAPH.md](docs/GRAPH.md) | `IvanLibrary.demo.GraphDemo` |

---

## Quick Start

### 1. Compile All Sources

Run from inside the repository root:

```bash
javac -d bin exceptions/*.java adt/*.java linkedlist/*.java stack/*.java queue/*.java sorting/*.java tree/*.java graph/*.java demo/*.java test/*.java
```

### 2. Package as a Reusable JAR

```bash
jar cf IvanLibrary-1.0.0.jar -C bin .
```

### 3. Run Automated Tests & Sorting Benchmark

Executes **198 unit test assertions** across 13 suites followed by an empirical sorting benchmark ($n = 1{,}000$):

```bash
java -cp bin IvanLibrary.test.TestRunner
```

### 4. Run Module Demos

```bash
java -cp bin IvanLibrary.demo.LinkedListDemo
java -cp bin IvanLibrary.demo.StackDemo
java -cp bin IvanLibrary.demo.QueueDemo
java -cp bin IvanLibrary.demo.SortingDemo
java -cp bin IvanLibrary.demo.TreeDemo
java -cp bin IvanLibrary.demo.GraphDemo
java -cp bin IvanLibrary.demo.LibraryDemo
```

*(You can also replace `bin` with `IvanLibrary-1.0.0.jar` after packaging.)*

---

## Reports & Documentation

- **[Technical Report (PDF)](./Technical_Report.pdf)**: Full technical report, ADT architecture, complexity analysis, complete API documentation, and demo outputs.
- **[MIMSE 2026 Report (PDF)](./Attendance_Report_MIMSE_2026.pdf)**: Attendance and participation report for MIMSE 2026.
- **[API Reference](docs/API_REFERENCE.md)**: Complete contract and method overview across all packages.
- Module Guides: [Linked List](docs/LINKED_LIST.md) | [Stack](docs/STACK.md) | [Queue](docs/QUEUE.md) | [Sorting](docs/SORTING.md) | [Tree](docs/TREE.md) | [Graph](docs/GRAPH.md)
