package IvanLibrary.demo;

import IvanLibrary.adt.Sorter;
import IvanLibrary.sorting.BubbleSorter;
import IvanLibrary.sorting.InsertionSorter;
import IvanLibrary.sorting.MergeSorter;
import IvanLibrary.sorting.QuickSorter;
import IvanLibrary.sorting.SelectionSorter;
import IvanLibrary.sorting.ShellSorter;
import IvanLibrary.sorting.SortMetrics;

/**
 * Standalone demonstration for the IvanLibrary.sorting module.
 */
public class SortingDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: SORTING MODULE (6 Sorters + Metrics)             ");
        System.out.println("=========================================================");

        Integer[] sample = { 64, 25, 12, 22, 11, 90, 34, 7, 45, 19, 83, 2 };
        System.out.println("\n--- 1. Integer Array Sorting & Metrics ---");
        System.out.println("Input array      : " + formatArray(sample));

        @SuppressWarnings("unchecked")
        Sorter<Integer>[] sorters = new Sorter[] {
            new BubbleSorter<Integer>(),
            new SelectionSorter<Integer>(),
            new InsertionSorter<Integer>(),
            new ShellSorter<Integer>(),
            new MergeSorter<Integer>(),
            new QuickSorter<Integer>()
        };

        Integer[] lastSorted = null;
        for (int i = 0; i < sorters.length; i++) {
            Integer[] copy = sample.clone();
            SortMetrics metrics = sorters[i].sort(copy);
            System.out.println("  " + metrics);
            lastSorted = copy;
        }
        System.out.println("Sorted result    : " + formatArray(lastSorted));

        System.out.println("\n--- 2. Generic Comparable<String> Sorting ---");
        String[] words = { "Mataram", "Senggigi", "Praya", "Bangsal", "Kuta", "Narmada" };
        System.out.println("Before MergeSort : " + formatArray(words));
        SortMetrics stringMetrics = new MergeSorter<String>().sort(words);
        System.out.println("After MergeSort  : " + formatArray(words));
        System.out.println("Metrics          : " + stringMetrics);
    }

    private static <T> String formatArray(T[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(arr[i]);
        }
        return sb.append("]").toString();
    }
}
