package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Shell Sort utilizing Knuth's increment sequence (h = 3h + 1: 1, 4, 13, 40, ...).
 *
 * @param <T> comparable element type
 */
public class ShellSorter<T extends Comparable<T>> implements Sorter<T> {

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        long start = System.nanoTime();
        long comparisons = 0;
        long shifts = 0;
        int n = data.length;

        int gap = 1;
        while (gap < n / 3) {
            gap = 3 * gap + 1;
        }

        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                T key = data[i];
                int j = i;
                while (j >= gap) {
                    comparisons++;
                    if (data[j - gap].compareTo(key) > 0) {
                        data[j] = data[j - gap];
                        shifts++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                data[j] = key;
            }
            gap /= 3;
        }
        return new SortMetrics(getAlgorithmName(), n, comparisons, shifts, System.nanoTime() - start);
    }

    @Override
    public String getAlgorithmName() {
        return "Shell Sort";
    }
}
