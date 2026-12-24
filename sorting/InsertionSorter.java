package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Insertion Sort, adaptive for nearly-sorted datasets (O(n) best case).
 *
 * @param <T> comparable element type
 */
public class InsertionSorter<T extends Comparable<T>> implements Sorter<T> {

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        long start = System.nanoTime();
        long comparisons = 0;
        long shifts = 0;
        int n = data.length;

        for (int i = 1; i < n; i++) {
            T key = data[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (data[j].compareTo(key) > 0) {
                    data[j + 1] = data[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            data[j + 1] = key;
        }
        return new SortMetrics(getAlgorithmName(), n, comparisons, shifts, System.nanoTime() - start);
    }

    @Override
    public String getAlgorithmName() {
        return "Insertion Sort";
    }
}
