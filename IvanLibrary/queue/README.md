# Package `IvanLibrary.queue`

Provides four `QueueADT<T>` implementations and a classic Stack + Queue utility:

- `CircularArrayQueue<T>`: Ring buffer with $O(1)$ amortized enqueue/dequeue.
- `LinkedQueue<T>`: Linked-node queue with $O(1)$ worst-case enqueue/dequeue.
- `DoublyLinkedQueue<T>`: Queue composed over `DoublyLinkedList<T>` ($O(1)$ operations).
- `MinPriorityQueue<T>`: Heap-backed priority queue with $O(\log n)$ enqueue/dequeue and $O(1)$ peek.
- `PalindromeChecker`: Exact and normalized palindrome verification using `StackADT` + `QueueADT`.
