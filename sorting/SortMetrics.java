package IvanLibrary.sorting;

/**
 * Immutable snapshot of empirical metrics collected during a sorting run.
 */
public final class SortMetrics {

    private final String algorithmName;
    private final int elementCount;
    private final long comparisons;
    private final long swaps;
    private final long elapsedNanos;

    public SortMetrics(String algorithmName, int elementCount, long comparisons, long swaps, long elapsedNanos) {
        this.algorithmName = algorithmName;
        this.elementCount = elementCount;
        this.comparisons = comparisons;
        this.swaps = swaps;
        this.elapsedNanos = elapsedNanos;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public int getElementCount() {
        return elementCount;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getElapsedNanos() {
        return elapsedNanos;
    }

    public double getElapsedMillis() {
        return elapsedNanos / 1_000_000.0;
    }

    @Override
    public String toString() {
        return String.format(
            "%-16s | n=%-5d | comparisons=%-8d | swaps=%-8d | time=%.3f ms",
            algorithmName, elementCount, comparisons, swaps, getElapsedMillis()
        );
    }
}
