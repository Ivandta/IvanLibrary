package IvanLibrary.linkedlist;

import IvanLibrary.adt.ListADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Generic Doubly Linked List implementation with head and tail pointers.
 * Index lookups traverse from the nearer end (head or tail) to halve
 * average traversal steps.
 *
 * @param <T> element type stored in the list
 */
public class DoublyLinkedList<T> implements ListADT<T> {

    private static final class Node<E> {
        E data;
        Node<E> prev;
        Node<E> next;

        Node(E data, Node<E> prev, Node<E> next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void addFirst(T element) {
        Node<T> node = new Node<>(element, null, head);
        if (head == null) {
            tail = node;
        } else {
            head.prev = node;
        }
        head = node;
        size++;
    }

    @Override
    public void addLast(T element) {
        Node<T> node = new Node<>(element, tail, null);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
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
        Node<T> target = nodeAt(index);
        Node<T> previous = target.prev;
        Node<T> inserted = new Node<>(element, previous, target);
        previous.next = inserted;
        target.prev = inserted;
        size++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DoublyLinkedList");
        }
        T removed = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return removed;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DoublyLinkedList");
        }
        T removed = tail.data;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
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
        Node<T> target = nodeAt(index);
        unlink(target);
        return target.data;
    }

    @Override
    public boolean remove(T element) {
        for (Node<T> current = head; current != null; current = current.next) {
            if (equalsValue(current.data, element)) {
                unlink(current);
                return true;
            }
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
        int index = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            if (equalsValue(current.data, element)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    @Override
    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    /**
     * Reverses the order of elements in place in O(n) time and O(1) space.
     */
    public void reverse() {
        Node<T> current = head;
        Node<T> temp = null;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) {
            tail = head;
            head = temp.prev;
        }
    }

    public Object[] toArray() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            result[i++] = current.data;
        }
        return result;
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

    private void unlink(Node<T> node) {
        if (node.prev == null) {
            head = node.next;
        } else {
            node.prev.next = node.next;
        }
        if (node.next == null) {
            tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
        node.prev = null;
        node.next = null;
        size--;
    }

    private Node<T> nodeAt(int index) {
        if (index < (size >> 1)) {
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        } else {
            Node<T> current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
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
