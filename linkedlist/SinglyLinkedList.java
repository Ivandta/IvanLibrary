package IvanLibrary.linkedlist;

import IvanLibrary.adt.ListADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Generic Singly Linked List implementation maintaining head and tail references.
 * Provides a lightweight, lower-memory alternative to {@link DoublyLinkedList}
 * under the same {@link ListADT} contract.
 *
 * @param <T> element type stored in the list
 */
public class SinglyLinkedList<T> implements ListADT<T> {

    private static final class Node<E> {
        E data;
        Node<E> next;

        Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void addFirst(T element) {
        Node<T> node = new Node<>(element, head);
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    @Override
    public void addLast(T element) {
        Node<T> node = new Node<>(element, null);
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
            throw new EmptyCollectionException("SinglyLinkedList");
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
    public T removeLast() {
        if (isEmpty()) {
            throw new EmptyCollectionException("SinglyLinkedList");
        }
        if (size == 1) {
            return removeFirst();
        }
        Node<T> prev = nodeAt(size - 2);
        T removed = tail.data;
        prev.next = null;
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
        if (equalsValue(head.data, element)) {
            removeFirst();
            return true;
        }
        Node<T> prev = head;
        while (prev.next != null) {
            if (equalsValue(prev.next.data, element)) {
                if (prev.next == tail) {
                    tail = prev;
                }
                prev.next = prev.next.next;
                size--;
                return true;
            }
            prev = prev.next;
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
        int idx = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            if (equalsValue(current.data, element)) {
                return idx;
            }
            idx++;
        }
        return -1;
    }

    @Override
    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    /**
     * Reverses the singly linked list in place in O(n) time and O(1) extra space.
     */
    public void reverse() {
        Node<T> prev = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        head = prev;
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
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> current = head; current != null; current = current.next) {
            if (current != head) {
                sb.append(", ");
            }
            sb.append(current.data);
        }
        return sb.append("]").toString();
    }

    private Node<T> nodeAt(int index) {
        Node<T> current = head;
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
