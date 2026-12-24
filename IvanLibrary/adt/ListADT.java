package IvanLibrary.adt;

/**
 * Abstract Data Type contract for an ordered, index-accessible linear list.
 *
 * @param <T> the type of elements held in this list
 */
public interface ListADT<T> {

    void addFirst(T element);

    void addLast(T element);

    void addAt(int index, T element);

    T removeFirst();

    T removeLast();

    T removeAt(int index);

    boolean remove(T element);

    T get(int index);

    T set(int index, T element);

    int indexOf(T element);

    boolean contains(T element);

    int size();

    boolean isEmpty();

    void clear();
}
