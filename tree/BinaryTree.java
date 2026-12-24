package IvanLibrary.tree;

import IvanLibrary.adt.ListADT;
import IvanLibrary.adt.QueueADT;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.queue.CircularArrayQueue;

/**
 * General-purpose Binary Tree (non-BST) supporting manual left/right child linking
 * (useful for Expression Trees and arbitrary hierarchies) as well as level-order
 * insertion, structural checks ({@code isFull}, {@code isComplete}), and all four traversals.
 *
 * @param <T> element type stored in each node (does not need to be Comparable)
 */
public class BinaryTree<T> {

    /**
     * Public node handle for manual binary tree construction ({@code setLeft}/{@code setRight}).
     */
    public static final class Node<E> {
        private E data;
        private Node<E> left;
        private Node<E> right;

        public Node(E data) {
            this.data = data;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getLeft() {
            return left;
        }

        public Node<E> setLeft(Node<E> left) {
            this.left = left;
            return left;
        }

        public Node<E> setLeft(E data) {
            this.left = new Node<>(data);
            return this.left;
        }

        public Node<E> getRight() {
            return right;
        }

        public Node<E> setRight(Node<E> right) {
            this.right = right;
            return right;
        }

        public Node<E> setRight(E data) {
            this.right = new Node<>(data);
            return this.right;
        }
    }

    private Node<T> root;

    public BinaryTree() {
        this.root = null;
    }

    public BinaryTree(T rootData) {
        this.root = new Node<>(rootData);
    }

    public Node<T> getRoot() {
        return root;
    }

    public void setRoot(Node<T> root) {
        this.root = root;
    }

    /**
     * Inserts a value into the first available position in level-order (left-to-right),
     * preserving the Complete Binary Tree property.
     */
    public void insertLevelOrder(T data) {
        Node<T> newNode = new Node<>(data);
        if (root == null) {
            root = newNode;
            return;
        }
        QueueADT<Node<T>> queue = new CircularArrayQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            if (current.left == null) {
                current.left = newNode;
                return;
            }
            queue.enqueue(current.left);

            if (current.right == null) {
                current.right = newNode;
                return;
            }
            queue.enqueue(current.right);
        }
    }

    public int size() {
        return countNodes(root);
    }

    private int countNodes(Node<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void clear() {
        root = null;
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node<T> node) {
        if (node == null) {
            return -1;
        }
        int lh = heightRec(node.left);
        int rh = heightRec(node.right);
        return 1 + (lh > rh ? lh : rh);
    }

    public boolean isFull() {
        return isFullRec(root);
    }

    private boolean isFullRec(Node<T> node) {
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

    public boolean isComplete() {
        if (root == null) {
            return true;
        }
        QueueADT<Node<T>> queue = new CircularArrayQueue<>();
        queue.enqueue(root);
        boolean mustBeLeaf = false;

        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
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

    public ListADT<T> preOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        preOrderRec(root, result);
        return result;
    }

    private void preOrderRec(Node<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        result.addLast(node.data);
        preOrderRec(node.left, result);
        preOrderRec(node.right, result);
    }

    public ListADT<T> inOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(Node<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        inOrderRec(node.left, result);
        result.addLast(node.data);
        inOrderRec(node.right, result);
    }

    public ListADT<T> postOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        postOrderRec(root, result);
        return result;
    }

    private void postOrderRec(Node<T> node, ListADT<T> result) {
        if (node == null) {
            return;
        }
        postOrderRec(node.left, result);
        postOrderRec(node.right, result);
        result.addLast(node.data);
    }

    public ListADT<T> levelOrder() {
        ListADT<T> result = new DoublyLinkedList<>();
        if (root == null) {
            return result;
        }
        QueueADT<Node<T>> queue = new CircularArrayQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            result.addLast(current.data);
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return result;
    }

    public String toPrettyString() {
        if (root == null) {
            return "(empty tree)";
        }
        StringBuilder sb = new StringBuilder();
        buildPretty(root, "", true, sb);
        return sb.toString();
    }

    private void buildPretty(Node<T> node, String prefix, boolean isTail, StringBuilder sb) {
        if (node.right != null) {
            buildPretty(node.right, prefix + (isTail ? "|   " : "    "), false, sb);
        }
        sb.append(prefix).append(isTail ? "\\-- " : "/-- ").append(node.data).append("\n");
        if (node.left != null) {
            buildPretty(node.left, prefix + (isTail ? "    " : "|   "), true, sb);
        }
    }
}
