package IvanLibrary.adt;

import IvanLibrary.sorting.SortMetrics;

/**
 * Strategy interface for comparison-based sorting algorithms.
 *
 * @param <T> the comparable element type to sort
 */
public interface Sorter<T extends Comparable<T>> {

    /**
     * Sorts the given array in ascending order in place and returns execution metrics.
     *
     * @param data the array to sort
     * @return recorded comparison, swap, and timing metrics
     */
    SortMetrics sort(T[] data);

    /**
     * Returns the human-readable name of this sorting algorithm.
     *
     * @return algorithm name
     */
    String getAlgorithmName();
}
