package IvanLibrary.stack;

import IvanLibrary.adt.StackADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Singly-linked node implementation of {@link StackADT}.
 * Guarantees strict O(1) worst-case push and pop without array resizing spikes.
 *
 * @param <T> element type stored in the stack
 */
public class LinkedStack<T> implements StackADT<T> {

    private static final class Node<E> {
        final E data;
        final Node<E> next;

        Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    public LinkedStack() {
        this.top = null;
        this.size = 0;
    }

    @Override
    public void push(T element) {
        top = new Node<>(element, top);
        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyCollectionException("LinkedStack");
        }
        T removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyCollectionException("LinkedStack");
        }
        return top.data;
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
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("LinkedStack(top->bottom)[");
        for (Node<T> current = top; current != null; current = current.next) {
            if (current != top) {
                sb.append(", ");
            }
            sb.append(current.data);
        }
        return sb.append("]").toString();
    }
}
