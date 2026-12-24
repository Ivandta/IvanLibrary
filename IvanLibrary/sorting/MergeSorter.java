package IvanLibrary.sorting;

import IvanLibrary.adt.Sorter;

/**
 * Generic Top-Down Merge Sort guaranteeing O(n log n) worst-case time and stability.
 *
 * @param <T> comparable element type
 */
public class MergeSorter<T extends Comparable<T>> implements Sorter<T> {

    private long comparisons;
    private long writes;

    @Override
    public SortMetrics sort(T[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        comparisons = 0;
        writes = 0;
        long start = System.nanoTime();

        if (data.length > 1) {
            Object[] auxiliary = new Object[data.length];
            mergeSort(data, auxiliary, 0, data.length - 1);
        }
        return new SortMetrics(getAlgorithmName(), data.length, comparisons, writes, System.nanoTime() - start);
    }

    private void mergeSort(T[] data, Object[] aux, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(data, aux, left, mid);
        mergeSort(data, aux, mid + 1, right);
        merge(data, aux, left, mid, right);
    }

    @SuppressWarnings("unchecked")
    private void merge(T[] data, Object[] aux, int left, int mid, int right) {
        for (int k = left; k <= right; k++) {
            aux[k] = data[k];
        }
        int i = left;
        int j = mid + 1;
        for (int k = left; k <= right; k++) {
            if (i > mid) {
                data[k] = (T) aux[j++];
            } else if (j > right) {
                data[k] = (T) aux[i++];
            } else {
                comparisons++;
                T leftVal = (T) aux[i];
                T rightVal = (T) aux[j];
                if (leftVal.compareTo(rightVal) <= 0) {
                    data[k] = leftVal;
                    i++;
                } else {
                    data[k] = rightVal;
                    j++;
                }
            }
            writes++;
        }
    }

    @Override
    public String getAlgorithmName() {
        return "Merge Sort";
    }
}
