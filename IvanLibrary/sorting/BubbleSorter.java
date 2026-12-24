package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Bubble Sort with early-termination flag when a pass performs no swaps.
 *
 * @param <T> comparable element type
 */
public class BubbleSorter<T extends Comparable<T>> implements Sorter<T> {

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        long start = System.nanoTime();
        long comparisons = 0;
        long swaps = 0;
        int n = data.length;

        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                comparisons++;
                if (data[j].compareTo(data[j + 1]) > 0) {
                    T temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return new SortMetrics(getAlgorithmName(), n, comparisons, swaps, System.nanoTime() - start);
    }

    @Override
    public String getAlgorithmName() {
        return "Bubble Sort";
    }
}
