package IvanLibrary.queue;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.linkedlist.DoublyLinkedList;

/**
 * FIFO Queue implementation composed internally on top of {@link DoublyLinkedList}.
 * Demonstrates ADT reuse with O(1) enqueue, dequeue, and front operations.
 *
 * @param <T> element type stored in the queue
 */
public class DoublyLinkedQueue<T> implements QueueADT<T> {

    private final DoublyLinkedList<T> list;

    public DoublyLinkedQueue() {
        this.list = new DoublyLinkedList<>();
    }

    @Override
    public void enqueue(T element) {
        list.addLast(element);
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DoublyLinkedQueue");
        }
        return list.removeFirst();
    }

    @Override
    public T front() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DoublyLinkedQueue");
        }
        return list.get(0);
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public String toString() {
        return "DoublyLinkedQueue(front->rear)" + list.toString();
    }
}
