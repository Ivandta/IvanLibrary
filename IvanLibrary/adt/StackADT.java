package IvanLibrary.adt;

/**
 * Abstract Data Type contract for a Last-In, First-Out (LIFO) stack.
 *
 * @param <T> the type of elements stored in the stack
 */
public interface StackADT<T> {

    void push(T element);

    T pop();

    T peek();

    int size();

    boolean isEmpty();

    void clear();
}
