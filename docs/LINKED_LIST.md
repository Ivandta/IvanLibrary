[Home](../README.md) | **[Linked List]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Sorting](SORTING.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.linkedlist`

Generic linked list implementations fulfilling the `IvanLibrary.adt.ListADT<T>` contract without relying on `java.util.LinkedList`.

## Classes Overview

| Class | Underlying Representation | Highlights |
| :--- | :--- | :--- |
| `DoublyLinkedList<T>` | Doubly-linked nodes (`prev`, `next`) with `head` and `tail` | $O(1)$ ends, bidirectional index lookup from nearer end, in-place `reverse()` |
| `SinglyLinkedList<T>` | Singly-linked nodes (`next`) with `head` and `tail` | Lower per-node memory footprint, $O(1)$ `addFirst`/`addLast`/`removeFirst`, in-place `reverse()` |
| `CircularLinkedList<T>` | Circular singly-linked ring with `tail` (`tail.next == head`) | $O(1)$ `addFirst`, `addLast`, `removeFirst`, and $O(1)$ `rotate()` for cyclic/round-robin workloads |

## Core API (`ListADT<T>`)

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `addFirst(T)` / `addLast(T)` / `addAt(int, T)` | `void` | Inserts elements at start, end, or arbitrary index |
| `removeFirst()` / `removeLast()` / `removeAt(int)` | `T` | Removes and returns elements; throws `EmptyCollectionException` if empty |
| `remove(T element)` | `boolean` | Removes first matching occurrence |
| `get(int)` / `set(int, T)` / `indexOf(T)` / `contains(T)` | `T` / `int` / `boolean` | Positional access and linear search |
| `reverse()` | `void` | Reverses list order in place using $O(1)$ extra space |
| `CircularLinkedList.rotate()` | `void` | Rotates the head node to the tail in $O(1)$ time |

## Complexity Summary

| Operation | `SinglyLinkedList` | `DoublyLinkedList` | `CircularLinkedList` |
| :--- | :--- | :--- | :--- |
| `addFirst`, `addLast`, `removeFirst` | $O(1)$ | $O(1)$ | $O(1)$ |
| `removeLast` | $O(n)$ | $O(1)$ | $O(n)$ |
| `get`, `set`, `addAt`, `removeAt` | $O(n)$ | $O(n)$ (halved avg) | $O(n)$ |
| `reverse` | $O(n)$ | $O(n)$ | $O(n)$ |
| `rotate` | — | — | $O(1)$ |

## Usage Example

```java
import IvanLibrary.linkedlist.CircularLinkedList;
import IvanLibrary.linkedlist.DoublyLinkedList;

DoublyLinkedList<String> cities = new DoublyLinkedList<>();
cities.addLast("Mataram");
cities.addFirst("Senggigi");
cities.reverse();

CircularLinkedList<String> tasks = new CircularLinkedList<>();
tasks.addLast("P1");
tasks.addLast("P2");
tasks.addLast("P3");
tasks.rotate();
System.out.println(tasks); // [P2, P3, P1]
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.LinkedListDemo
```

### Expected Output

```text
=========================================================
  DEMO: LINKED LIST MODULE (Doubly, Singly & Circular)   
=========================================================

--- 1. DoublyLinkedList Operations ---
Initial list     : [Senggigi, Mataram, Selong, Praya]
Element at idx 2 : Selong
After reverse()  : [Praya, Selong, Mataram, Senggigi]
Remove 'Praya'   : [Selong, Mataram, Senggigi] (size=3)

--- 2. SinglyLinkedList Operations ---
Initial singly   : [5, 10, 20, 30]
After reverse()  : [30, 20, 10, 5]

--- 3. CircularLinkedList (Round-Robin Rotation) ---
Initial cycle    : [Process-A, Process-B, Process-C]
After 1 rotate() : [Process-B, Process-C, Process-A]
After reverse()  : [Process-A, Process-C, Process-B]

--- 4. Empty Collection Guard ---
Guard caught     : The CircularLinkedList is empty.
```

---

Prev: [Home](../README.md) | Next: [Stack](STACK.md)
