package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Quick Sort utilizing Median-of-Three pivot selection to mitigate
 * quadratic degradation on sorted or reverse-sorted inputs.
 *
 * @param <T> comparable element type
 */
public class QuickSorter<T extends Comparable<T>> implements Sorter<T> {

    private long comparisons;
    private long swaps;

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        comparisons = 0;
        swaps = 0;
        long start = System.nanoTime();

        if (data.length > 1) {
            quickSort(data, 0, data.length - 1);
        }
        return new SortMetrics(getAlgorithmName(), data.length, comparisons, swaps, System.nanoTime() - start);
    }

    private void quickSort(T[] data, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(data, low, high);
            quickSort(data, low, pivotIndex - 1);
            quickSort(data, pivotIndex + 1, high);
        }
    }

    private int partition(T[] data, int low, int high) {
        if (high - low >= 2) {
            int mid = low + (high - low) / 2;
            if (compare(data[mid], data[low]) < 0) {
                swap(data, low, mid);
            }
            if (compare(data[high], data[low]) < 0) {
                swap(data, low, high);
            }
            if (compare(data[mid], data[high]) < 0) {
                swap(data, mid, high);
            }
        }
        T pivot = data[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(data[j], pivot) <= 0) {
                i++;
                if (i != j) {
                    swap(data, i, j);
                }
            }
        }
        if (i + 1 != high) {
            swap(data, i + 1, high);
        }
        return i + 1;
    }

    private int compare(T a, T b) {
        comparisons++;
        return a.compareTo(b);
    }

    private void swap(T[] data, int i, int j) {
        T temp = data[i];
        data[i] = data[j];
        data[j] = temp;
        swaps++;
    }

    @Override
    public String getAlgorithmName() {
        return "Quick Sort";
    }
}
