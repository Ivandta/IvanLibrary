package IvanLibrary.stack;

import IvanLibrary.adt.StackADT;
import IvanLibrary.exceptions.EmptyCollectionException;

/**
 * Resizable array-backed Stack (LIFO) implementation.
 * Automatically doubles capacity when full and halves capacity
 * when utilization drops to 25% (down to a minimum floor).
 *
 * @param <T> element type stored in the stack
 */
public class DynamicArrayStack<T> implements StackADT<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private Object[] elements;
    private int top;

    public DynamicArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    public DynamicArrayStack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive.");
        }
        this.elements = new Object[initialCapacity];
        this.top = 0;
    }

    @Override
    public void push(T element) {
        if (top == elements.length) {
            resize(elements.length * 2);
        }
        elements[top++] = element;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DynamicArrayStack");
        }
        T removed = (T) elements[--top];
        elements[top] = null; // Prevent loitering for GC
        if (elements.length > DEFAULT_CAPACITY && top <= elements.length / 4) {
            resize(elements.length / 2);
        }
        return removed;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyCollectionException("DynamicArrayStack");
        }
        return (T) elements[top - 1];
    }

    @Override
    public int size() {
        return top;
    }

    public int capacity() {
        return elements.length;
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public void clear() {
        elements = new Object[DEFAULT_CAPACITY];
        top = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Stack(top->bottom)[");
        for (int i = top - 1; i >= 0; i--) {
            if (i < top - 1) {
                sb.append(", ");
            }
            sb.append(elements[i]);
        }
        return sb.append("]").toString();
    }

    private void resize(int newCapacity) {
        Object[] updated = new Object[newCapacity];
        System.arraycopy(elements, 0, updated, 0, top);
        elements = updated;
    }
}
