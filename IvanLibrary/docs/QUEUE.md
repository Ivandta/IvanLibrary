[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Stack](STACK.md) | **[Queue]** | [Sorting](SORTING.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.queue`

FIFO and priority-ordered queue implementations fulfilling `IvanLibrary.adt.QueueADT<T>`, plus a Stack + Queue palindrome utility.

## Classes Overview

| Class | Ordering / Backing | Highlights |
| :--- | :--- | :--- |
| `CircularArrayQueue<T>` | FIFO (Ring Buffer) | Modular head/tail wrap-around; auto-grows & shrinks cleanly |
| `LinkedQueue<T>` | FIFO (Singly-Linked Nodes) | Guaranteed $O(1)$ worst-case enqueue and dequeue |
| `DoublyLinkedQueue<T>` | FIFO (`DoublyLinkedList<T>`) | Composes `DoublyLinkedList` for clean $O(1)$ FIFO operations |
| `MinPriorityQueue<T>` | Priority (`BinaryHeap<T>`) | Dequeues minimum element first in $O(\log n)$ time; used by Dijkstra & Prim |
| `PalindromeChecker` | Stack + Queue Utility | Exact and normalized palindrome checks comparing `DynamicArrayStack` vs. `CircularArrayQueue` |

## Complexity Summary

| Operation | `CircularArrayQueue` | `LinkedQueue` / `DoublyLinkedQueue` | `MinPriorityQueue` |
| :--- | :--- | :--- | :--- |
| `enqueue` | $O(1)$ amortized | $O(1)$ worst-case | $O(\log n)$ |
| `dequeue` | $O(1)$ amortized | $O(1)$ worst-case | $O(\log n)$ |
| `front` | $O(1)$ | $O(1)$ | $O(1)$ |
| `PalindromeChecker` | $O(n)$ time, $O(n)$ space | — | — |

## Usage Example

```java
import IvanLibrary.adt.QueueADT;
import IvanLibrary.queue.DoublyLinkedQueue;
import IvanLibrary.queue.PalindromeChecker;

QueueADT<String> q = new DoublyLinkedQueue<>();
q.enqueue("First");
q.enqueue("Second");
System.out.println(q.dequeue()); // First

System.out.println(PalindromeChecker.isPalindromeNormalized("Kasur ini rusak")); // true
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.QueueDemo
```

### Expected Output

```text
=========================================================
  DEMO: QUEUE MODULE (Circular, Linked, Doubly & PQ)     
=========================================================

--- 1. CircularArrayQueue (Wrap-Around & Expansion) ---
Initial queue    : Queue(front->rear)[Report.pdf, Slides.pptx, Chart.png] (cap=3)
Dequeue job      : Report.pdf
After wrap+grow  : Queue(front->rear)[Slides.pptx, Chart.png, Appendix.docx, Summary.pdf] (cap=6)

--- 2. LinkedQueue & DoublyLinkedQueue ---
LinkedQueue      : LinkedQueue(front->rear)[Ticket-01, Ticket-02] | dequeue=Ticket-01
DoublyLinkedQueue: DoublyLinkedQueue(front->rear)[Order-A, Order-B] | dequeue=Order-A

--- 3. MinPriorityQueue (Heap-Backed Ordering) ---
Dequeue order    : 5 -> 15 -> 25 -> 30 -> 40

--- 4. PalindromeChecker (Stack + Queue) ---
  'level'           -> exact=true
  'mataram'         -> exact=false
  'Kasur ini rusak' -> normalized=true

--- 5. Empty Queue Guard ---
Guard caught     : The DoublyLinkedQueue is empty.
```

---

Prev: [Stack](STACK.md) | Next: [Sorting](SORTING.md)
