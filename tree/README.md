# Package `IvanLibrary.tree`

Provides three tree-based structures:

- `BinarySearchTree<T>` (`TreeADT<T>`): Insert, search, delete (0/1/2 children), min/max, height, `isFull`, `isComplete`, `isPerfect`, 4 traversals, and ASCII view.
- `BinaryTree<T>`: General non-BST binary tree supporting manual `setLeft`/`setRight` (e.g., Expression Trees), level-order insertion, `isFull`, `isComplete`, and 4 traversals.
- `BinaryHeap<T>`: Array-backed Min-Heap or Max-Heap with $O(\log n)$ insert/extract and $O(n)$ `buildFrom(T[])`.

---

- **Full Usage Guide & Sample Output:** [docs/TREE.md](../docs/TREE.md)
- **API Reference:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
- **Run Demo:** `java -cp bin IvanLibrary.demo.TreeDemo`
- [Back to Home](../README.md)