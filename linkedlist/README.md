# Package `IvanLibrary.linkedlist`

Provides three interchangeable `ListADT<T>` implementations: `SinglyLinkedList<T>`, `DoublyLinkedList<T>`, and `CircularLinkedList<T>`.

## Complexity Comparison

| Operation | `SinglyLinkedList` | `DoublyLinkedList` | `CircularLinkedList` |
| :--- | :--- | :--- | :--- |
| `addFirst`, `addLast`, `removeFirst` | $O(1)$ | $O(1)$ | $O(1)$ |
| `removeLast` | $O(n)$ | $O(1)$ | $O(n)$ |
| `get`, `set`, `addAt`, `removeAt` | $O(n)$ | $O(n)$ (halved avg) | $O(n)$ |
| `rotate` / `reverse` | `reverse` $O(n)$ | `reverse` $O(n)$ | `rotate` $O(1)$, `reverse` $O(n)$ |

---

- **Full Usage Guide & Sample Output:** [docs/LINKED_LIST.md](../docs/LINKED_LIST.md)
- **API Reference:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
- **Run Demo:** `java -cp bin IvanLibrary.demo.LinkedListDemo`
- [Back to Home](../README.md)