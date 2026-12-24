package IvanLibrary.tree;

import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Array-backed Binary Heap supporting both Min-Heap and Max-Heap ordering.
 * Provides O(log n) insertion and root extraction, O(1) peek, and in-place
 * array heapification in O(n) time.
 *
 * @param <T> comparable element type stored in the heap
 */
public class BinaryHeap<T extends Comparable<T>> {

    private static final int DEFAULT_CAPACITY = 16;

    private final boolean minHeap;
    private Object[] heap;
    private int size;

    /**
     * Constructs a Min-Heap (smallest element at the root).
     */
    public BinaryHeap() {
        this(true, DEFAULT_CAPACITY);
    }

    /**
     * Constructs a Min-Heap or Max-Heap.
     *
     * @param minHeap {@code true} for Min-Heap, {@code false} for Max-Heap
     */
    public BinaryHeap(boolean minHeap) {
        this(minHeap, DEFAULT_CAPACITY);
    }

    public BinaryHeap(boolean minHeap, int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive.");
        }
        this.minHeap = minHeap;
        this.heap = new Object[initialCapacity];
        this.size = 0;
    }

    public void insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Null values are not permitted in BinaryHeap.");
        }
        if (size == heap.length) {
            resize(heap.length * 2);
        }
        heap[size] = value;
        siftUp(size);
        size++;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyCollectionException("BinaryHeap");
        }
        return elementAt(0);
    }

    public T extractRoot() {
        if (isEmpty()) {
            throw new EmptyCollectionException("BinaryHeap");
        }
        T root = elementAt(0);
        size--;
        heap[0] = heap[size];
        heap[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        if (heap.length > DEFAULT_CAPACITY && size <= heap.length / 4) {
            resize(heap.length / 2);
        }
        return root;
    }

    /**
     * Builds a heap from all elements in the given array in O(n) time using Floyd's heapify.
     */
    public void buildFrom(T[] items) {
        if (items == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }
        int cap = items.length > DEFAULT_CAPACITY ? items.length : DEFAULT_CAPACITY;
        this.heap = new Object[cap];
        this.size = items.length;
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                throw new IllegalArgumentException("Null values are not permitted in BinaryHeap.");
            }
            this.heap[i] = items[i];
        }
        for (int i = (size / 2) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    public boolean isMinHeap() {
        return minHeap;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        heap = new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(minHeap ? "MinHeap[" : "MaxHeap[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(heap[i]);
        }
        return sb.append("]").toString();
    }

    private void siftUp(int index) {
        int current = index;
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (hasHigherPriority(elementAt(current), elementAt(parent))) {
                swap(current, parent);
                current = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int current = index;
        while (true) {
            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int preferred = current;

            if (left < size && hasHigherPriority(elementAt(left), elementAt(preferred))) {
                preferred = left;
            }
            if (right < size && hasHigherPriority(elementAt(right), elementAt(preferred))) {
                preferred = right;
            }
            if (preferred == current) {
                break;
            }
            swap(current, preferred);
            current = preferred;
        }
    }

    private boolean hasHigherPriority(T a, T b) {
        int cmp = a.compareTo(b);
        return minHeap ? cmp < 0 : cmp > 0;
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) heap[index];
    }

    private void swap(int i, int j) {
        Object temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void resize(int newCapacity) {
        Object[] updated = new Object[newCapacity];
        System.arraycopy(heap, 0, updated, 0, size);
        heap = updated;
    }
}
