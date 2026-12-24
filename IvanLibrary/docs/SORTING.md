[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[Sorting]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.sorting`

Generic comparison-based sorting algorithms built around the `IvanLibrary.adt.Sorter<T extends Comparable<T>>` strategy interface, with built-in execution metrics via `SortMetrics`.

## Classes Overview

| Class | Strategy | Key Optimization |
| :--- | :--- | :--- |
| `BubbleSorter<T>` | Adjacent exchange | Early-exit flag terminates immediately when a pass makes no swaps |
| `SelectionSorter<T>` | Minimum selection | Performs at most $n - 1$ swaps (useful when writes are expensive) |
| `InsertionSorter<T>` | Incremental insertion | Adaptive $O(n)$ behavior on nearly-sorted inputs |
| `ShellSorter<T>` | Gapped insertion | Uses Knuth's increment sequence ($h = 3h + 1$: 1, 4, 13, 40, ...) |
| `MergeSorter<T>` | Divide & conquer | Guaranteed $O(n \log n)$ worst-case and stable ordering |
| `QuickSorter<T>` | Partition exchange | Median-of-Three pivot selection avoids worst-case degradation on sorted arrays |
| `SortMetrics` | Immutable result record | Captures `algorithmName`, `elementCount`, `comparisons`, `swaps`, and `elapsedNanos` |

## Core API

| Type | Method | Description |
| :--- | :--- | :--- |
| `Sorter<T>` | `SortMetrics sort(T[] data)` | Sorts `data` in ascending order in place and returns recorded metrics |
| `Sorter<T>` | `String getAlgorithmName()` | Returns human-readable name of the sorter |
| `SortMetrics` | `getComparisons()`, `getSwaps()`, `getElapsedNanos()`, `getElapsedMillis()` | Accessors for empirical benchmarking |

## Complexity Summary

| Algorithm | Best | Average | Worst | Extra Space | Stable |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `BubbleSorter` | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Yes |
| `SelectionSorter` | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | No |
| `InsertionSorter` | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Yes |
| `ShellSorter` (Knuth) | $O(n \log n)$ | $\approx O(n^{1.25})$ | $O(n^{1.5})$ | $O(1)$ | No |
| `MergeSorter` | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Yes |
| `QuickSorter` (Median-of-3) | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$ | No |

## Usage Example

```java
import IvanLibrary.adt.Sorter;
import IvanLibrary.sorting.QuickSorter;
import IvanLibrary.sorting.SortMetrics;

Integer[] data = { 42, 15, 8, 23, 4, 16 };
Sorter<Integer> sorter = new QuickSorter<>();
SortMetrics metrics = sorter.sort(data);
System.out.println(metrics);
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.SortingDemo
```

### Expected Output

```text
=========================================================
  DEMO: SORTING MODULE (6 Sorters + Metrics)             
=========================================================

--- 1. Integer Array Sorting & Metrics ---
Input array      : [64, 25, 12, 22, 11, 90, 34, 7, 45, 19, 83, 2]
  Bubble Sort      | n=12    | comparisons=66       | swaps=37       | time=0.012 ms
  Selection Sort   | n=12    | comparisons=66       | swaps=10       | time=0.008 ms
  Insertion Sort   | n=12    | comparisons=44       | swaps=37       | time=0.007 ms
  Shell Sort       | n=12    | comparisons=31       | swaps=18       | time=0.006 ms
  Merge Sort       | n=12    | comparisons=31       | swaps=44       | time=0.015 ms
  Quick Sort       | n=12    | comparisons=34       | swaps=16       | time=0.011 ms
Sorted result    : [2, 7, 11, 12, 19, 22, 25, 34, 45, 64, 83, 90]

--- 2. Generic Comparable<String> Sorting ---
Before MergeSort : [Mataram, Senggigi, Praya, Bangsal, Kuta, Narmada]
After MergeSort  : [Bangsal, Kuta, Mataram, Narmada, Praya, Senggigi]
Metrics          : Merge Sort       | n=6     | comparisons=11       | swaps=16       | time=0.009 ms
```

*(Note: Execution times vary slightly depending on JVM warm-up and hardware.)*

---

Prev: [Queue](QUEUE.md) | Next: [Tree](TREE.md)
