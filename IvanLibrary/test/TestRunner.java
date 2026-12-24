package IvanLibrary.test;

import IvanLibrary.adt.ListADT;
import IvanLibrary.adt.Sorter;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.graph.GraphAnalyzer;
import IvanLibrary.graph.GraphTraversal;
import IvanLibrary.graph.ShortestPathSolver;
import IvanLibrary.graph.SpanningTreeSolver;
import IvanLibrary.graph.WeightedGraph;
import IvanLibrary.linkedlist.CircularLinkedList;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.linkedlist.SinglyLinkedList;
import IvanLibrary.queue.CircularArrayQueue;
import IvanLibrary.queue.DoublyLinkedQueue;
import IvanLibrary.queue.LinkedQueue;
import IvanLibrary.queue.MinPriorityQueue;
import IvanLibrary.queue.PalindromeChecker;
import IvanLibrary.sorting.BubbleSorter;
import IvanLibrary.sorting.InsertionSorter;
import IvanLibrary.sorting.MergeSorter;
import IvanLibrary.sorting.QuickSorter;
import IvanLibrary.sorting.SelectionSorter;
import IvanLibrary.sorting.ShellSorter;
import IvanLibrary.sorting.SortMetrics;
import IvanLibrary.stack.DynamicArrayStack;
import IvanLibrary.stack.ExpressionConverter;
import IvanLibrary.stack.LinkedStack;
import IvanLibrary.tree.BinaryHeap;
import IvanLibrary.tree.BinarySearchTree;
import IvanLibrary.tree.BinaryTree;

/**
 * Zero-dependency unit test and empirical benchmark suite for IvanLibrary.
 * Validates correctness, boundary conditions, exceptions, and sorting performance.
 */
public class TestRunner {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("      IvanLibrary — Automated Unit Tests & Evaluation    ");
        System.out.println("=========================================================");

        testDoublyLinkedList();
        testSinglyLinkedList();
        testCircularLinkedList();
        testDynamicArrayStack();
        testLinkedStackAndExpressionConverter();
        testCircularArrayQueue();
        testLinkedDoublyAndPriorityQueues();
        testPalindromeChecker();
        testSortingAlgorithms();
        testBinarySearchTree();
        testGeneralBinaryTree();
        testBinaryHeap();
        testWeightedGraphAndSolvers();

        System.out.println("\n---------------------------------------------------------");
        System.out.println("Test Summary: " + passed + " passed, " + failed + " failed.");
        System.out.println("---------------------------------------------------------");

        runSortingBenchmark(1000);

        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testDoublyLinkedList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        assertTrue("DoublyList initially empty", list.isEmpty());
        assertThrows("DoublyList removeFirst on empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                list.removeFirst();
            }
        });

        list.addLast(10);
        list.addLast(30);
        list.addFirst(5);
        list.addAt(2, 20);
        assertEquals("DoublyList content after inserts", "[5, 10, 20, 30]", list.toString());
        assertEquals("DoublyList bidirectional get(3)", Integer.valueOf(30), list.get(3));

        list.reverse();
        assertEquals("DoublyList after reverse", "[30, 20, 10, 5]", list.toString());

        assertTrue("DoublyList remove existing", list.remove(20));
        assertFalse("DoublyList remove non-existent", list.remove(999));
        assertEquals("DoublyList removeAt middle", Integer.valueOf(10), list.removeAt(1));
        assertEquals("DoublyList size", Integer.valueOf(2), Integer.valueOf(list.size()));
    }

    private static void testSinglyLinkedList() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue("SinglyList initially empty", list.isEmpty());
        assertThrows("SinglyList removeLast on empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                list.removeLast();
            }
        });

        list.addLast("B");
        list.addFirst("A");
        list.addLast("D");
        list.addAt(2, "C");
        assertEquals("SinglyList content", "[A, B, C, D]", list.toString());

        list.reverse();
        assertEquals("SinglyList reversed", "[D, C, B, A]", list.toString());
        assertEquals("SinglyList removeLast", "A", list.removeLast());
        assertTrue("SinglyList remove C", list.remove("C"));
        assertEquals("SinglyList final", "[D, B]", list.toString());
    }

    private static void testCircularLinkedList() {
        CircularLinkedList<String> cll = new CircularLinkedList<>();
        assertTrue("CircularList initially empty", cll.isEmpty());
        assertThrows("CircularList removeFirst on empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                cll.removeFirst();
            }
        });

        cll.addLast("B");
        cll.addFirst("A");
        cll.addLast("C");
        cll.addAt(3, "D");
        assertEquals("CircularList content", "[A, B, C, D]", cll.toString());

        cll.rotate();
        assertEquals("CircularList after rotate()", "[B, C, D, A]", cll.toString());

        cll.reverse();
        assertEquals("CircularList after reverse()", "[A, D, C, B]", cll.toString());

        assertEquals("CircularList removeLast", "B", cll.removeLast());
        assertTrue("CircularList remove head A", cll.remove("A"));
        assertEquals("CircularList remaining", "[D, C]", cll.toString());
    }

    private static void testDynamicArrayStack() {
        DynamicArrayStack<Integer> stack = new DynamicArrayStack<>(2);
        assertTrue("DynamicArrayStack initially empty", stack.isEmpty());
        assertThrows("DynamicArrayStack pop empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                stack.pop();
            }
        });

        for (int i = 1; i <= 25; i++) {
            stack.push(i);
        }
        assertEquals("DynamicArrayStack size after growth", Integer.valueOf(25), Integer.valueOf(stack.size()));
        assertEquals("DynamicArrayStack peek", Integer.valueOf(25), stack.peek());

        for (int i = 25; i >= 1; i--) {
            assertEquals("DynamicArrayStack LIFO pop " + i, Integer.valueOf(i), stack.pop());
        }
        assertTrue("DynamicArrayStack empty after draining", stack.isEmpty());
    }

    private static void testLinkedStackAndExpressionConverter() {
        LinkedStack<String> stack = new LinkedStack<>();
        assertTrue("LinkedStack initially empty", stack.isEmpty());
        assertThrows("LinkedStack peek empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                stack.peek();
            }
        });

        stack.push("first");
        stack.push("second");
        assertEquals("LinkedStack pop", "second", stack.pop());
        assertEquals("LinkedStack peek", "first", stack.peek());

        assertTrue("Balanced nested brackets", ExpressionConverter.isBalancedParentheses("{x+(y-[a+b])}"));
        assertFalse("Mismatched nested brackets", ExpressionConverter.isBalancedParentheses("{x+(y-[a+b)]}"));
        assertFalse("Unclosed opening bracket", ExpressionConverter.isBalancedParentheses("((a+b)"));
        assertFalse("Extra closing bracket", ExpressionConverter.isBalancedParentheses("a+b)"));

        String postfix1 = ExpressionConverter.infixToPostfix("(3 + 4) * 2 - 6 / 3");
        assertEquals("Infix to Postfix arithmetic", "3 4 + 2 * 6 3 / -", postfix1);
        assertEquals("Evaluate Postfix arithmetic", Double.valueOf(12.0), Double.valueOf(ExpressionConverter.evaluatePostfix(postfix1)));

        String postfix2 = ExpressionConverter.infixToPostfix("2 ^ 3 ^ 2");
        assertEquals("Right-associative exponentiation", "2 3 2 ^ ^", postfix2);
        assertEquals("Evaluate 2^(3^2)=512", Double.valueOf(512.0), Double.valueOf(ExpressionConverter.evaluatePostfix(postfix2)));
    }

    private static void testCircularArrayQueue() {
        CircularArrayQueue<String> queue = new CircularArrayQueue<>(3);
        assertTrue("CircularQueue initially empty", queue.isEmpty());
        assertThrows("CircularQueue dequeue empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                queue.dequeue();
            }
        });

        queue.enqueue("A");
        queue.enqueue("B");
        assertEquals("CircularQueue dequeue A", "A", queue.dequeue());
        queue.enqueue("C");
        queue.enqueue("D");
        queue.enqueue("E");
        assertEquals("CircularQueue front is B", "B", queue.front());
        assertEquals("CircularQueue size after wrap & resize", Integer.valueOf(4), Integer.valueOf(queue.size()));
        assertEquals("CircularQueue dequeue B", "B", queue.dequeue());
        assertEquals("CircularQueue dequeue C", "C", queue.dequeue());
        assertEquals("CircularQueue dequeue D", "D", queue.dequeue());
        assertEquals("CircularQueue dequeue E", "E", queue.dequeue());
        assertTrue("CircularQueue empty at end", queue.isEmpty());
    }

    private static void testLinkedDoublyAndPriorityQueues() {
        LinkedQueue<Integer> lq = new LinkedQueue<>();
        assertTrue("LinkedQueue initially empty", lq.isEmpty());
        lq.enqueue(1);
        lq.enqueue(2);
        lq.enqueue(3);
        assertEquals("LinkedQueue dequeue 1", Integer.valueOf(1), lq.dequeue());
        assertEquals("LinkedQueue front 2", Integer.valueOf(2), lq.front());

        DoublyLinkedQueue<String> dq = new DoublyLinkedQueue<>();
        assertTrue("DoublyLinkedQueue initially empty", dq.isEmpty());
        assertThrows("DoublyLinkedQueue dequeue empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                dq.dequeue();
            }
        });
        dq.enqueue("X");
        dq.enqueue("Y");
        assertEquals("DoublyLinkedQueue front", "X", dq.front());
        assertEquals("DoublyLinkedQueue dequeue X", "X", dq.dequeue());
        assertEquals("DoublyLinkedQueue dequeue Y", "Y", dq.dequeue());
        assertTrue("DoublyLinkedQueue empty at end", dq.isEmpty());

        MinPriorityQueue<Integer> pq = new MinPriorityQueue<>();
        assertThrows("MinPriorityQueue dequeue empty", EmptyCollectionException.class, new Runnable() {
            @Override
            public void run() {
                pq.dequeue();
            }
        });
        pq.enqueue(40);
        pq.enqueue(10);
        pq.enqueue(30);
        pq.enqueue(20);
        assertEquals("PQ dequeue 1st min", Integer.valueOf(10), pq.dequeue());
        assertEquals("PQ dequeue 2nd min", Integer.valueOf(20), pq.dequeue());
        assertEquals("PQ dequeue 3rd min", Integer.valueOf(30), pq.dequeue());
        assertEquals("PQ dequeue 4th min", Integer.valueOf(40), pq.dequeue());
        assertTrue("PQ empty after drain", pq.isEmpty());
    }

    private static void testPalindromeChecker() {
        assertTrue("Palindrome 'radar'", PalindromeChecker.isPalindrome("radar"));
        assertTrue("Palindrome single char 'a'", PalindromeChecker.isPalindrome("a"));
        assertTrue("Palindrome empty string", PalindromeChecker.isPalindrome(""));
        assertFalse("Non-palindrome 'lombok'", PalindromeChecker.isPalindrome("lombok"));
        assertTrue("Normalized palindrome phrase", PalindromeChecker.isPalindromeNormalized("Kasur ini rusak"));
        assertTrue("Normalized palindrome with punctuation", PalindromeChecker.isPalindromeNormalized("A man, a plan, a canal: Panama"));
        assertFalse("Normalized non-palindrome", PalindromeChecker.isPalindromeNormalized("Hello, World!"));
    }

    private static void testSortingAlgorithms() {
        @SuppressWarnings("unchecked")
        Sorter<Integer>[] sorters = new Sorter[] {
            new BubbleSorter<Integer>(),
            new SelectionSorter<Integer>(),
            new InsertionSorter<Integer>(),
            new ShellSorter<Integer>(),
            new MergeSorter<Integer>(),
            new QuickSorter<Integer>()
        };

        Integer[][] cases = {
            {},
            { 42 },
            { 1, 2, 3, 4, 5 },
            { 9, 7, 5, 3, 1 },
            { 5, 1, 5, 2, 5, 1, 3 },
            { 38, 27, 43, 3, 9, 82, 10, -5, 0, 19 }
        };

        for (int s = 0; s < sorters.length; s++) {
            Sorter<Integer> sorter = sorters[s];
            for (int c = 0; c < cases.length; c++) {
                Integer[] data = cases[c].clone();
                sorter.sort(data);
                assertTrue(sorter.getAlgorithmName() + " sorted case #" + c, isSorted(data));
            }
        }
    }

    private static void testBinarySearchTree() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        assertTrue("BST initially empty", bst.isEmpty());
        assertEquals("Empty BST height", Integer.valueOf(-1), Integer.valueOf(bst.height()));

        int[] keys = { 50, 30, 70, 20, 40, 60, 80 };
        for (int k : keys) {
            assertTrue("BST insert " + k, bst.insert(k));
        }
        assertFalse("BST duplicate insert rejected", bst.insert(50));
        assertEquals("BST inOrder sorted", "[20, 30, 40, 50, 60, 70, 80]", bst.inOrder().toString());
        assertEquals("BST levelOrder", "[50, 30, 70, 20, 40, 60, 80]", bst.levelOrder().toString());
        assertEquals("BST min", Integer.valueOf(20), bst.findMin());
        assertEquals("BST max", Integer.valueOf(80), bst.findMax());
        assertEquals("BST height", Integer.valueOf(2), Integer.valueOf(bst.height()));
        assertTrue("Balanced 7-node BST isFull", bst.isFull());
        assertTrue("Balanced 7-node BST isComplete", bst.isComplete());
        assertTrue("Balanced 7-node BST isPerfect", bst.isPerfect());

        assertTrue("BST delete leaf 20", bst.delete(20));
        assertFalse("BST after deleting 20 not full", bst.isFull());
        assertFalse("BST after deleting 20 not complete", bst.isComplete());
        assertTrue("BST delete 1-child 30", bst.delete(30));
        assertTrue("BST delete 2-child root 50", bst.delete(50));
        assertFalse("BST delete missing 999", bst.delete(999));
        assertEquals("BST inOrder after deletions", "[40, 60, 70, 80]", bst.inOrder().toString());
    }

    private static void testGeneralBinaryTree() {
        BinaryTree<String> expr = new BinaryTree<>("+");
        BinaryTree.Node<String> left = expr.getRoot().setLeft("*");
        left.setLeft("2");
        left.setRight("3");
        BinaryTree.Node<String> right = expr.getRoot().setRight("/");
        right.setLeft("8");
        right.setRight("4");

        assertEquals("ExprTree preOrder", "[+, *, 2, 3, /, 8, 4]", expr.preOrder().toString());
        assertEquals("ExprTree inOrder", "[2, *, 3, +, 8, /, 4]", expr.inOrder().toString());
        assertEquals("ExprTree postOrder", "[2, 3, *, 8, 4, /, +]", expr.postOrder().toString());
        assertEquals("ExprTree levelOrder", "[+, *, /, 2, 3, 8, 4]", expr.levelOrder().toString());
        assertTrue("ExprTree isFull", expr.isFull());
        assertTrue("ExprTree isComplete", expr.isComplete());

        BinaryTree<Integer> complete = new BinaryTree<>();
        for (int i = 1; i <= 6; i++) {
            complete.insertLevelOrder(i);
        }
        assertEquals("Level-order inserted tree", "[1, 2, 3, 4, 5, 6]", complete.levelOrder().toString());
        assertTrue("Level-order tree isComplete", complete.isComplete());
        assertFalse("6-node tree is not full", complete.isFull());
    }

    private static void testBinaryHeap() {
        BinaryHeap<Integer> maxHeap = new BinaryHeap<>(false);
        maxHeap.buildFrom(new Integer[] { 12, 3, 45, 7, 29, 18 });
        assertEquals("MaxHeap root is 45", Integer.valueOf(45), maxHeap.peek());
        assertEquals("MaxHeap extract 45", Integer.valueOf(45), maxHeap.extractRoot());
        assertEquals("MaxHeap extract 29", Integer.valueOf(29), maxHeap.extractRoot());
        assertEquals("MaxHeap extract 18", Integer.valueOf(18), maxHeap.extractRoot());
        assertEquals("MaxHeap remaining size", Integer.valueOf(3), Integer.valueOf(maxHeap.size()));
    }

    private static void testWeightedGraphAndSolvers() {
        WeightedGraph<String> g = new WeightedGraph<>(false);
        g.addEdge("A", "B", 5);
        g.addEdge("A", "C", 4);
        g.addEdge("B", "C", 3);
        g.addEdge("B", "D", 6);
        g.addEdge("B", "E", 7);
        g.addEdge("C", "D", 8);
        g.addEdge("C", "E", 9);
        g.addEdge("D", "E", 4);
        g.addEdge("D", "F", 3);
        g.addEdge("E", "F", 5);

        assertEquals("Graph vertex count", Integer.valueOf(6), Integer.valueOf(g.vertexCount()));
        assertEquals("Graph edge count", Integer.valueOf(10), Integer.valueOf(g.edgeCount()));
        assertEquals("Edge weight B-C", Integer.valueOf(3), Integer.valueOf(g.getEdgeWeight("B", "C")));

        assertEquals("BFS from A", "[A, B, C, D, E, F]", GraphTraversal.breadthFirstSearch(g, "A").toString());
        assertEquals("Iterative DFS visits 6 vertices", Integer.valueOf(6), Integer.valueOf(GraphTraversal.depthFirstSearch(g, "A").size()));
        assertEquals("Recursive DFS visits 6 vertices", Integer.valueOf(6), Integer.valueOf(GraphTraversal.depthFirstSearchRecursive(g, "A").size()));

        // Verify classroom A-F Dijkstra and MST invariants (MST=20, A->F=14)
        assertEquals("Dijkstra A->F distance", Integer.valueOf(14), Integer.valueOf(ShortestPathSolver.shortestDistance(g, "A", "F")));
        assertEquals("Dijkstra A->F path", "A -> B -> D -> F (total cost: 14)", ShortestPathSolver.shortestPath(g, "A", "F"));

        String prim = SpanningTreeSolver.prim(g, "A");
        String kruskal = SpanningTreeSolver.kruskal(g);
        assertTrue("Prim MST total weight is 20", prim.endsWith("(total weight: 20)"));
        assertTrue("Kruskal MST total weight is 20", kruskal.endsWith("(total weight: 20)"));
        assertTrue("Undirected graph has cycle", GraphAnalyzer.hasCycle(g));
        assertTrue("Undirected graph is connected", GraphAnalyzer.isConnected(g));

        // Disconnected vertex check
        g.addVertex("Z");
        assertEquals("Unreachable vertex path", "No path found", ShortestPathSolver.shortestPath(g, "A", "Z"));
        assertFalse("Graph no longer connected", GraphAnalyzer.isConnected(g));
        assertEquals("Two connected components", Integer.valueOf(2), Integer.valueOf(GraphAnalyzer.countConnectedComponents(g)));

        // Negative weight check: MST allowed, Dijkstra rejects
        WeightedGraph<String> neg = new WeightedGraph<>(false);
        neg.addEdge("P", "Q", -2);
        neg.addEdge("Q", "R", 5);
        neg.addEdge("P", "R", 4);
        assertTrue("Prim handles negative edge (total 2)", SpanningTreeSolver.prim(neg, "P").endsWith("(total weight: 2)"));
        assertTrue("Kruskal handles negative edge (total 2)", SpanningTreeSolver.kruskal(neg).endsWith("(total weight: 2)"));
        assertThrows("Dijkstra rejects negative edge", IllegalArgumentException.class, new Runnable() {
            @Override
            public void run() {
                ShortestPathSolver.shortestPath(neg, "P", "R");
            }
        });

        // Directed DAG + Kahn & DFS Topological Sort
        WeightedGraph<String> dag = new WeightedGraph<>(true);
        dag.addEdge("A", "B");
        dag.addEdge("A", "C");
        dag.addEdge("B", "D");
        dag.addEdge("C", "D");
        assertFalse("DAG has no cycle", GraphAnalyzer.hasCycle(dag));

        ListADT<String> kahnOrder = GraphAnalyzer.topologicalSort(dag);
        assertEquals("Kahn TopoSort order", "[A, B, C, D]", kahnOrder.toString());

        ListADT<String> dfsOrder = GraphAnalyzer.topologicalSortDFS(dag);
        assertEquals("DFS TopoSort size is 4", Integer.valueOf(4), Integer.valueOf(dfsOrder.size()));
        assertTrue("DFS TopoSort respects A before B & C, D last",
                dfsOrder.indexOf("A") < dfsOrder.indexOf("B")
                && dfsOrder.indexOf("A") < dfsOrder.indexOf("C")
                && dfsOrder.indexOf("B") < dfsOrder.indexOf("D")
                && dfsOrder.indexOf("C") < dfsOrder.indexOf("D"));

        // Introduce cycle D -> A and verify both TopoSort methods throw IllegalStateException
        dag.addEdge("D", "A");
        assertTrue("Directed cycle detected", GraphAnalyzer.hasCycle(dag));
        assertThrows("Kahn TopoSort rejects cyclic graph", IllegalStateException.class, new Runnable() {
            @Override
            public void run() {
                GraphAnalyzer.topologicalSort(dag);
            }
        });
        assertThrows("DFS TopoSort rejects cyclic graph", IllegalStateException.class, new Runnable() {
            @Override
            public void run() {
                GraphAnalyzer.topologicalSortDFS(dag);
            }
        });
    }

    private static void runSortingBenchmark(int n) {
        System.out.println("\n[Empirical Benchmark] Random Dataset (n = " + n + ")");
        Integer[] baseline = new Integer[n];
        long seed = 20261224L;
        for (int i = 0; i < n; i++) {
            seed = (seed * 1664525L + 1013904223L) & 0xFFFFFFFFL;
            baseline[i] = (int) (seed % 10000);
        }

        @SuppressWarnings("unchecked")
        Sorter<Integer>[] sorters = new Sorter[] {
            new BubbleSorter<Integer>(),
            new SelectionSorter<Integer>(),
            new InsertionSorter<Integer>(),
            new ShellSorter<Integer>(),
            new MergeSorter<Integer>(),
            new QuickSorter<Integer>()
        };

        for (int i = 0; i < sorters.length; i++) {
            Integer[] copy = baseline.clone();
            SortMetrics metrics = sorters[i].sort(copy);
            System.out.println("  " + metrics);
        }
    }

    private static boolean isSorted(Integer[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1].compareTo(arr[i]) > 0) {
                return false;
            }
        }
        return true;
    }

    private static void assertTrue(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  [PASS] " + label);
        } else {
            failed++;
            System.out.println("  [FAIL] " + label);
        }
    }

    private static void assertFalse(String label, boolean condition) {
        assertTrue(label, !condition);
    }

    private static void assertEquals(String label, Object expected, Object actual) {
        boolean eq = expected == null ? actual == null : expected.equals(actual);
        if (eq) {
            passed++;
            System.out.println("  [PASS] " + label);
        } else {
            failed++;
            System.out.println("  [FAIL] " + label + " | expected=" + expected + ", actual=" + actual);
        }
    }

    private static void assertThrows(String label, Class<? extends Throwable> expectedType, Runnable action) {
        try {
            action.run();
            failed++;
            System.out.println("  [FAIL] " + label + " | expected " + expectedType.getSimpleName() + " but none thrown");
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                passed++;
                System.out.println("  [PASS] " + label);
            } else {
                failed++;
                System.out.println("  [FAIL] " + label + " | expected " + expectedType.getSimpleName() + ", got " + t.getClass().getSimpleName());
            }
        }
    }
}
