package IvanLibrary.queue;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Circular ring-buffer Queue (FIFO) implementation.
 * Uses modular arithmetic to achieve O(1) amortized enqueue and dequeue
 * without shifting elements.
 *
 * @param <T> element type stored in the queue
 */
public class CircularArrayQueue<T> implements QueueADT<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private Object[] buffer;
    private int headIndex;
    private int tailIndex;
    private int size;

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CircularArrayQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive.");
        }
        this.buffer = new Object[initialCapacity];
        this.headIndex = 0;
        this.tailIndex = 0;
        this.size = 0;
    }

    @Override
    public void enqueue(T element) {
        if (size == buffer.length) {
            resize(buffer.length * 2);
        }
        buffer[tailIndex] = element;
        tailIndex = (tailIndex + 1) % buffer.length;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyCollectionException("CircularArrayQueue");
        }
        T removed = (T) buffer[headIndex];
        buffer[headIndex] = null;
        headIndex = (headIndex + 1) % buffer.length;
        size--;
        if (buffer.length > DEFAULT_CAPACITY && size <= buffer.length / 4) {
            resize(buffer.length / 2);
        }
        return removed;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T front() {
        if (isEmpty()) {
            throw new EmptyCollectionException("CircularArrayQueue");
        }
        return (T) buffer[headIndex];
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return buffer.length;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        buffer = new Object[DEFAULT_CAPACITY];
        headIndex = 0;
        tailIndex = 0;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Queue(front->rear)[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(buffer[(headIndex + i) % buffer.length]);
        }
        return sb.append("]").toString();
    }

    private void resize(int newCapacity) {
        Object[] updated = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            updated[i] = buffer[(headIndex + i) % buffer.length];
        }
        buffer = updated;
        headIndex = 0;
        tailIndex = size;
    }
}
