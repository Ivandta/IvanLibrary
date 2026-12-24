[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Sorting](SORTING.md) | **[Tree]** | [Graph](GRAPH.md) | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.tree`

Hierarchical tree data structures supporting Binary Search Trees, general Binary Trees (such as Expression Trees), and Binary Heaps.

## Classes Overview

| Class | Contract / Mode | Highlights |
| :--- | :--- | :--- |
| `BinarySearchTree<T>` | `TreeADT<T>` | Generic BST with 0/1/2-child deletion, `isFull()`, `isComplete()`, `isPerfect()`, 4 traversals, min/max, height, and ASCII `toPrettyString()` |
| `BinaryTree<T>` | General Binary Tree (non-BST) | Supports manual `setLeft`/`setRight` node linking (e.g., Expression Trees), `insertLevelOrder(T)`, `isFull()`, `isComplete()`, and all 4 traversals |
| `BinaryHeap<T>` | Configurable Min-Heap / Max-Heap | Resizable binary heap array with $O(\log n)$ `insert`/`extractRoot` and $O(n)$ bottom-up Floyd `buildFrom(T[])` |

## Complexity Summary

| Operation | `BinarySearchTree` (Balanced / Skewed) | `BinaryTree` | `BinaryHeap` |
| :--- | :--- | :--- | :--- |
| `insert` | $O(\log n)$ / $O(n)$ | $O(n)$ (`insertLevelOrder`) | $O(\log n)$ |
| `delete` / `extractRoot` | $O(\log n)$ / $O(n)$ | — | $O(\log n)$ |
| `isFull`, `isComplete`, Traversals | $O(n)$ | $O(n)$ | — |
| `findMin` / `findMax` / `peek` | $O(\log n)$ / $O(n)$ | — | $O(1)$ (root) |
| `buildFrom` | — | — | $O(n)$ |

## Usage Example

```java
import IvanLibrary.tree.BinarySearchTree;
import IvanLibrary.tree.BinaryTree;

BinarySearchTree<Integer> bst = new BinarySearchTree<>();
bst.insert(50);
bst.insert(30);
bst.insert(70);
System.out.println("Full=" + bst.isFull() + ", Complete=" + bst.isComplete()); // true, true

BinaryTree<String> expr = new BinaryTree<>("+");
expr.getRoot().setLeft("2");
expr.getRoot().setRight("3");
System.out.println(expr.postOrder()); // [2, 3, +]
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.TreeDemo
```

### Expected Output

```text
=========================================================
  DEMO: TREE MODULE (BST, BinaryTree & BinaryHeap)       
=========================================================

--- 1. BinarySearchTree Traversals & Structural Checks ---
ASCII Tree Layout:
|       /-- 80
|   /-- 70
|   |   \-- 60
\-- 50
    |   /-- 40
    \-- 30
        \-- 20
In-Order         : [20, 30, 40, 50, 60, 70, 80]
Pre-Order        : [50, 30, 20, 40, 70, 60, 80]
Post-Order       : [20, 40, 30, 60, 80, 70, 50]
Level-Order      : [50, 30, 70, 20, 40, 60, 80]
isFull=true, isComplete=true, isPerfect=true, height=2
After delete(70) : In-Order=[20, 30, 40, 50, 60, 80], isFull=false, isComplete=true

--- 2. General BinaryTree (Expression Tree: 2*3 + 8/4) ---
Prefix  (Pre)    : [+, *, 2, 3, /, 8, 4]
Infix   (In)     : [2, *, 3, +, 8, /, 4]
Postfix (Post)   : [2, 3, *, 8, 4, /, +]
Level-Order      : [+, *, /, 2, 3, 8, 4]

--- 3. BinaryHeap (Max-Heap & Floyd O(n) Heapify) ---
Built MaxHeap    : MaxHeap[85, 40, 60, 15, 25, 10]
Extract 1st max  : 85
Extract 2nd max  : 60
```

---

Prev: [Sorting](SORTING.md) | Next: [Graph](GRAPH.md)
