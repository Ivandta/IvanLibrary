package IvanLibrary.queue;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.tree.BinaryHeap;

/**
 * Priority Queue implementation backed internally by {@link BinaryHeap}.
 * Elements are dequeued in natural ascending priority order (smallest first)
 * in O(log n) time.
 *
 * @param <T> comparable element type stored in the priority queue
 */
public class MinPriorityQueue<T extends Comparable<T>> implements QueueADT<T> {

    private final BinaryHeap<T> heap;

    public MinPriorityQueue() {
        this.heap = new BinaryHeap<>(true);
    }

    @Override
    public void enqueue(T element) {
        heap.insert(element);
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyCollectionException("MinPriorityQueue");
        }
        return heap.extractRoot();
    }

    @Override
    public T front() {
        if (isEmpty()) {
            throw new EmptyCollectionException("MinPriorityQueue");
        }
        return heap.peek();
    }

    @Override
    public int size() {
        return heap.size();
    }

    @Override
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    @Override
    public void clear() {
        heap.clear();
    }

    @Override
    public String toString() {
        return "MinPriorityQueue" + heap.toString().substring("MinHeap".length());
    }
}
