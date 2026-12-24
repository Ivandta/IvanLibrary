package IvanLibrary.adt;

/**
 * Abstract Data Type contract for an ordered binary search tree.
 *
 * @param <T> the comparable element type stored in the tree
 */
public interface TreeADT<T extends Comparable<T>> {

    boolean insert(T value);

    boolean contains(T value);

    boolean delete(T value);

    T findMin();

    T findMax();

    int height();

    boolean isFull();

    boolean isComplete();

    int size();

    boolean isEmpty();

    void clear();

    ListADT<T> inOrder();

    ListADT<T> preOrder();

    ListADT<T> postOrder();

    ListADT<T> levelOrder();
}
