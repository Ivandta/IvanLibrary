# Package `IvanLibrary.sorting`

Provides 6 generic comparison-based sorting implementations of `Sorter<T>`, each returning a `SortMetrics` record.

## Algorithm Comparison

| Algorithm | Best | Average | Worst | Extra Space | Stable |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `BubbleSorter` | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Yes |
| `SelectionSorter` | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | No |
| `InsertionSorter` | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Yes |
| `ShellSorter` (Knuth) | $O(n \log n)$ | $O(n^{1.25})$ | $O(n^{1.5})$ | $O(1)$ | No |
| `MergeSorter` | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Yes |
| `QuickSorter` (Median-of-3) | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$ | No |

## Usage Example

```java
Integer[] numbers = { 42, 15, 8, 23, 4, 16 };
Sorter<Integer> sorter = new QuickSorter<>();
SortMetrics metrics = sorter.sort(numbers);
System.out.println(metrics);
```

---

- **Full Usage Guide & Sample Output:** [docs/SORTING.md](../docs/SORTING.md)
- **API Reference:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
- **Run Demo:** `java -cp bin IvanLibrary.demo.SortingDemo`
- [Back to Home](../README.md)