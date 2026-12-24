package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Selection Sort that minimizes write operations (at most n - 1 swaps).
 *
 * @param <T> comparable element type
 */
public class SelectionSorter<T extends Comparable<T>> implements Sorter<T> {

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        long start = System.nanoTime();
        long comparisons = 0;
        long swaps = 0;
        int n = data.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (data[j].compareTo(data[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                T temp = data[i];
                data[i] = data[minIndex];
                data[minIndex] = temp;
                swaps++;
            }
        }
        return new SortMetrics(getAlgorithmName(), n, comparisons, swaps, System.nanoTime() - start);
    }

    @Override
    public String getAlgorithmName() {
        return "Selection Sort";
    }
}
