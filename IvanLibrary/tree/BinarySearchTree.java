package IvanLibrary.tree;

import IvanLibrary.adt.ListADT;
import IvanLibrary.adt.QueueADT;
import IvanLibrary.adt.TreeADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.CircularArrayQueue;

/**
 * Generic Binary Search Tree (BST) implementation.
 * Supports insertion, search, deletion (0, 1, or 2 children), min/max queries,
 * height computation, structural checks (full, complete, perfect), four standard
 * traversals, and ASCII visualization.
 *
 * @param <T> comparable value type stored in the tree
 */
public class BinarySearchTree<T extends Comparable<T>> implements TreeADT<T> {

    private static final class TreeNode<E> {
        E value;
        TreeNode<E> left;
        TreeNode<E> right;

        TreeNode(E value) {
            this.value = value;
        }
    }

    private TreeNode<T> root;
    private int size;

    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    @Override
    public boolean insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Null values are not permitted in BinarySearchTree.");
        }
        int previousSize = size;
        root = insertRec(root, value);
        return size > previousSize;
    }

    private TreeNode<T> insertRec(TreeNode<T> node, T value) {
        if (node == null) {
            size++;
            return new TreeNode<>(value);
        }
        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = insertRec(node.left, value);
        } else if (cmp > 0) {
            node.right = insertRec(node.right, value);
        }
        return node; // Duplicates are ignored
    }

    @Override
    public boolean contains(T value) {
        if (value == null) {
            return false;
        }
        TreeNode<T> current = root;
        while (current != null) {
            int cmp = value.compareTo(current.value);
            if (cmp == 0) {
                return true;
            }
            current = cmp < 0 ? current.left : current.right;
        }
        return false;
    }

    @Override
    public boolean delete(T value) {
        if (value == null || root == null) {
            return false;
        }
        int previousSize = size;
        root = deleteRec(root, value);
        return size < previousSize;
    }

    private TreeNode<T> deleteRec(TreeNode<T> node, T value) {
        if (node == null) {
            return null;
        }
        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = deleteRec(node.left, value);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, value);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            // Two children: replace with in-order successor (minimum in right subtree)
            TreeNode<T> successor = minNode(node.right);
            node.value = successor.value;
            node.right = deleteRec(node.right, successor.value);
        }
        return node;
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("BinarySearchTree");
        }
        return minNode(root).value;
    }

    @Override
    public T findMax() {
        if (isEmpty()) {
            throw new EmptyCollectionException("BinarySearchTree");
        }
        TreeNode<T> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    @Override
    public int height() {
        return heightRec(root);
    }

    private int heightRec(TreeNode<T> node) {
        if (node == null) {
            return -1;
        }
        int leftHeight = heightRec(node.left);
        int rightHeight = heightRec(node.right);
        return 1 + (leftHeight > rightHeight ? leftHeight : rightHeight);
    }

    /**
     * Checks whether the tree is a strictly/full binary tree (every node has 0 or 2 children).
     */
    @Override
    public boolean isFull() {
        return isFullRec(root);
    }

    private boolean isFullRec(TreeNode<T> node) {
        if (node == null) {
            return true;
        }
        if (node.left == null && node.right == null) {
            return true;
        }
        if (node.left != null && node.right != null) {
            return isFullRec(node.left) && isFullRec(node.right);
        }
        return false;
    }

    /**
     * Checks whether all levels are completely filled except possibly the last,
     * which is filled from left to right.
     */
    @Override
    public boolean isComplete() {
        if (root == null) {
            return true;
        }
        QueueADT<TreeNode<T>> queue = new CircularArrayQueue<>();
        queue.enqueue(root);
        boolean mustBeLeaf = false;

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.dequeue();
            if (current.left != null) {
                if (mustBeLeaf) {
                    return false;
                }
                queue.enqueue(current.left);
            } else {
                mustBeLeaf = true;
            }

            if (current.right != null) {
                if (mustBeLeaf) {
                    return false;
                }
                queue.enqueue(current.right);
            } else {
                mustBeLeaf = true;
            }
        }
        return true;
    }

    /**
     * Checks whether every level of the tree is completely filled (n == 2^(h+1) - 1).
     */
    public boolean isPerfect() {
        if (root == null) {
            return true;
        }
        int h = height();
        return h < 30 && size == ((1 << (h + 1)) - 1);
    }

    @Override
    public ListADT<T> inOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(TreeNode<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        inOrderRec(node.left, result);
        result.addLast(node.value);
        inOrderRec(node.right, result);
    }

    @Override
    public ListADT<T> preOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        preOrderRec(root, result);
        return result;
    }

    private void preOrderRec(TreeNode<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        result.addLast(node.value);
        preOrderRec(node.left, result);
        preOrderRec(node.right, result);
    }

    @Override
    public ListADT<T> postOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        postOrderRec(root, result);
        return result;
    }

    private void postOrderRec(TreeNode<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        postOrderRec(node.left, result);
        postOrderRec(node.right, result);
        result.addLast(node.value);
    }

    @Override
    public ListADT<T> levelOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        if (root == null) {
            return result;
        }
        QueueADT<TreeNode<T>> queue = new CircularArrayQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.dequeue();
            result.addLast(current.value);
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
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
        root = null;
        size = 0;
    }

    /**
     * Generates a readable sideways ASCII layout of the tree structure.
     */
    public String toPrettyString() {
        if (root == null) {
            return "(empty tree)";
        }
        StringBuilder sb = new StringBuilder();
        buildPretty(root, "", true, sb);
        return sb.toString();
    }

    private void buildPretty(TreeNode<T> node, String prefix, boolean isTail, StringBuilder sb) {
        if (node.right != null) {
            buildPretty(node.right, prefix + (isTail ? "|   " : "    "), false, sb);
        }
        sb.append(prefix).append(isTail ? "\\-- " : "/-- ").append(node.value).append("\n");
        if (node.left != null) {
            buildPretty(node.left, prefix + (isTail ? "    " : "|   "), true, sb);
        }
    }

    private TreeNode<T> minNode(TreeNode<T> node) {
        TreeNode<T> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
}
