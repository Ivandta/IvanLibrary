# Package `IvanLibrary.queue`

Provides four `QueueADT<T>` implementations and a classic Stack + Queue utility:

- `CircularArrayQueue<T>`: Ring buffer with $O(1)$ amortized enqueue/dequeue.
- `LinkedQueue<T>`: Linked-node queue with $O(1)$ worst-case enqueue/dequeue.
- `DoublyLinkedQueue<T>`: Queue composed over `DoublyLinkedList<T>` ($O(1)$ operations).
- `MinPriorityQueue<T>`: Heap-backed priority queue with $O(\log n)$ enqueue/dequeue and $O(1)$ peek.
- `PalindromeChecker`: Exact and normalized palindrome verification using `StackADT` + `QueueADT`.

---

- **Full Usage Guide & Sample Output:** [docs/QUEUE.md](../docs/QUEUE.md)
- **API Reference:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
- **Run Demo:** `java -cp bin IvanLibrary.demo.QueueDemo`
- [Back to Home](../README.md)