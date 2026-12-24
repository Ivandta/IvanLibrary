package IvanLibrary.adt;

/**
 * Abstract Data Type contract for a First-In, First-Out (FIFO) queue.
 *
 * @param <T> the type of elements stored in the queue
 */
public interface QueueADT<T> {

    void enqueue(T element);

    T dequeue();

    T front();

    int size();

    boolean isEmpty();

    void clear();
}
