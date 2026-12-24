package IvanLibrary.demo;

import IvanLibrary.tree.BinaryHeap;
import IvanLibrary.tree.BinarySearchTree;
import IvanLibrary.tree.BinaryTree;

/**
 * Standalone demonstration for the IvanLibrary.tree module.
 */
public class TreeDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: TREE MODULE (BST, BinaryTree & BinaryHeap)       ");
        System.out.println("=========================================================");

        System.out.println("\n--- 1. BinarySearchTree Traversals & Structural Checks ---");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] values = { 50, 30, 70, 20, 40, 60, 80 };
        for (int i = 0; i < values.length; i++) {
            bst.insert(values[i]);
        }

        System.out.println("ASCII Tree Layout:");
        System.out.print(bst.toPrettyString());
        System.out.println("In-Order         : " + bst.inOrder());
        System.out.println("Pre-Order        : " + bst.preOrder());
        System.out.println("Post-Order       : " + bst.postOrder());
        System.out.println("Level-Order      : " + bst.levelOrder());
        System.out.println("isFull=" + bst.isFull() + ", isComplete=" + bst.isComplete()
                + ", isPerfect=" + bst.isPerfect() + ", height=" + bst.height());

        bst.delete(70);
        System.out.println("After delete(70) : In-Order=" + bst.inOrder()
                + ", isFull=" + bst.isFull() + ", isComplete=" + bst.isComplete());

        System.out.println("\n--- 2. General BinaryTree (Expression Tree: 2*3 + 8/4) ---");
        BinaryTree<String> exprTree = new BinaryTree<>("+");
        BinaryTree.Node<String> mul = exprTree.getRoot().setLeft("*");
        mul.setLeft("2");
        mul.setRight("3");
        BinaryTree.Node<String> div = exprTree.getRoot().setRight("/");
        div.setLeft("8");
        div.setRight("4");

        System.out.println("Prefix  (Pre)    : " + exprTree.preOrder());
        System.out.println("Infix   (In)     : " + exprTree.inOrder());
        System.out.println("Postfix (Post)   : " + exprTree.postOrder());
        System.out.println("Level-Order      : " + exprTree.levelOrder());

        System.out.println("\n--- 3. BinaryHeap (Max-Heap & Floyd O(n) Heapify) ---");
        BinaryHeap<Integer> maxHeap = new BinaryHeap<>(false);
        maxHeap.buildFrom(new Integer[] { 15, 40, 10, 85, 25, 60 });
        System.out.println("Built MaxHeap    : " + maxHeap);
        System.out.println("Extract 1st max  : " + maxHeap.extractRoot());
        System.out.println("Extract 2nd max  : " + maxHeap.extractRoot());
    }
}
