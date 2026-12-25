# Package `IvanLibrary.adt`

Defines the six formal generic Abstract Data Type (ADT) contracts implemented across **IvanLibrary**:

| Interface | Implemented By | Package |
| :--- | :--- | :--- |
| `ListADT<T>` | `SinglyLinkedList`, `DoublyLinkedList`, `CircularLinkedList` | `IvanLibrary.linkedlist` |
| `StackADT<T>` | `DynamicArrayStack`, `LinkedStack` | `IvanLibrary.stack` |
| `QueueADT<T>` | `CircularArrayQueue`, `LinkedQueue`, `DoublyLinkedQueue`, `MinPriorityQueue` | `IvanLibrary.queue` |
| `Sorter<T>` | `BubbleSorter`, `SelectionSorter`, `InsertionSorter`, `ShellSorter`, `MergeSorter`, `QuickSorter` | `IvanLibrary.sorting` |
| `TreeADT<T>` | `BinarySearchTree` | `IvanLibrary.tree` |
| `GraphADT<T>` | `WeightedGraph` | `IvanLibrary.graph` |

- **Complete API Specification:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)