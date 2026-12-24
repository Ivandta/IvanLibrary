package IvanLibrary.linkedlist;

import IvanLibrary.adt.ListADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Generic Circular Singly Linked List implementation maintaining a single
 * {@code tail} reference where {@code tail.next} always points to the head node.
 * Achieves O(1) insertion at both ends, O(1) removal from the front, and
 * O(1) cyclic rotation.
 *
 * @param <T> element type stored in the list
 */
public class CircularLinkedList<T> implements ListADT<T> {

    private static final class Node<E> {
        E data;
        Node<E> next;

        Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> tail;
    private int size;

    public CircularLinkedList() {
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void addFirst(T element) {
        if (tail == null) {
            Node<T> node = new Node<>(element, null);
            node.next = node;
            tail = node;
        } else {
            Node<T> node = new Node<>(element, tail.next);
            tail.next = node;
        }
        size++;
    }

    @Override
    public void addLast(T element) {
        addFirst(element);
        tail = tail.next;
    }

    @Override
    public void addAt(int index, T element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of range [0, " + size + "]");
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        if (index == size) {
            addLast(element);
            return;
        }
        Node<T> prev = nodeAt(index - 1);
        prev.next = new Node<>(element, prev.next);
        size++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new EmptyCollectionException("CircularLinkedList");
        }
        Node<T> head = tail.next;
        T removed = head.data;
        if (size == 1) {
            tail = null;
        } else {
            tail.next = head.next;
        }
        size--;
        return removed;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new EmptyCollectionException("CircularLinkedList");
        }
        if (size == 1) {
            return removeFirst();
        }
        Node<T> prev = nodeAt(size - 2);
        T removed = tail.data;
        prev.next = tail.next;
        tail = prev;
        size--;
        return removed;
    }

    @Override
    public T removeAt(int index) {
        checkElementIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        Node<T> prev = nodeAt(index - 1);
        T removed = prev.next.data;
        prev.next = prev.next.next;
        size--;
        return removed;
    }

    @Override
    public boolean remove(T element) {
        if (isEmpty()) {
            return false;
        }
        Node<T> prev = tail;
        Node<T> current = tail.next;
        for (int i = 0; i < size; i++) {
            if (equalsValue(current.data, element)) {
                if (size == 1) {
                    tail = null;
                } else {
                    prev.next = current.next;
                    if (current == tail) {
                        tail = prev;
                    }
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    @Override
    public T get(int index) {
        checkElementIndex(index);
        return nodeAt(index).data;
    }

    @Override
    public T set(int index, T element) {
        checkElementIndex(index);
        Node<T> target = nodeAt(index);
        T old = target.data;
        target.data = element;
        return old;
    }

    @Override
    public int indexOf(T element) {
        if (isEmpty()) {
            return -1;
        }
        Node<T> current = tail.next;
        for (int i = 0; i < size; i++) {
            if (equalsValue(current.data, element)) {
                return i;
            }
            current = current.next;
        }
        return -1;
    }

    @Override
    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    /**
     * Rotates the circular list by one step so the current head moves to the tail in O(1) time.
     */
    public void rotate() {
        if (tail != null) {
            tail = tail.next;
        }
    }

    /**
     * Reverses the order of elements in place in O(n) time and O(1) space.
     */
    public void reverse() {
        if (size <= 1) {
            return;
        }
        Node<T> prev = tail;
        Node<T> current = tail.next;
        Node<T> oldHead = current;
        for (int i = 0; i < size; i++) {
            Node<T> nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        tail = oldHead;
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
        tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (tail != null) {
            Node<T> current = tail.next;
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(current.data);
                current = current.next;
            }
        }
        return sb.append("]").toString();
    }

    private Node<T> nodeAt(int index) {
        Node<T> current = tail.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of range [0, " + (size - 1) + "]");
        }
    }

    private boolean equalsValue(T a, T b) {
        return a == null ? b == null : a.equals(b);
    }
}
