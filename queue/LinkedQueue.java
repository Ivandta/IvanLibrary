package IvanLibrary.queue;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Singly-linked node implementation of {@link QueueADT}.
 * Maintains front and rear pointers for guaranteed O(1) worst-case
 * enqueue and dequeue without array reallocation.
 *
 * @param <T> element type stored in the queue
 */
public class LinkedQueue<T> implements QueueADT<T> {

    private static final class Node<E> {
        final E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void enqueue(T element) {
        Node<T> node = new Node<>(element);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyCollectionException("LinkedQueue");
        }
        T removed = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return removed;
    }

    @Override
    public T front() {
        if (isEmpty()) {
            throw new EmptyCollectionException("LinkedQueue");
        }
        return head.data;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("LinkedQueue(front->rear)[");
        for (Node<T> current = head; current != null; current = current.next) {
            if (current != head) {
                sb.append(", ");
            }
            sb.append(current.data);
        }
        return sb.append("]").toString();
    }
}
