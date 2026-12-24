package IvanLibrary.demo;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.queue.CircularArrayQueue;
import IvanLibrary.queue.DoublyLinkedQueue;
import IvanLibrary.queue.LinkedQueue;
import IvanLibrary.queue.MinPriorityQueue;
import IvanLibrary.queue.PalindromeChecker;

/**
 * Standalone demonstration for the IvanLibrary.queue module.
 */
public class QueueDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: QUEUE MODULE (Circular, Linked, Doubly & PQ)     ");
        System.out.println("=========================================================");

        System.out.println("\n--- 1. CircularArrayQueue (Wrap-Around & Expansion) ---");
        CircularArrayQueue<String> spooler = new CircularArrayQueue<>(3);
        spooler.enqueue("Report.pdf");
        spooler.enqueue("Slides.pptx");
        spooler.enqueue("Chart.png");
        System.out.println("Initial queue    : " + spooler + " (cap=" + spooler.capacity() + ")");
        System.out.println("Dequeue job      : " + spooler.dequeue());
        spooler.enqueue("Appendix.docx");
        spooler.enqueue("Summary.pdf");
        System.out.println("After wrap+grow  : " + spooler + " (cap=" + spooler.capacity() + ")");

        System.out.println("\n--- 2. LinkedQueue & DoublyLinkedQueue ---");
        QueueADT<String> linkedQ = new LinkedQueue<>();
        linkedQ.enqueue("Ticket-01");
        linkedQ.enqueue("Ticket-02");
        System.out.println("LinkedQueue      : " + linkedQ + " | dequeue=" + linkedQ.dequeue());

        QueueADT<String> doublyQ = new DoublyLinkedQueue<>();
        doublyQ.enqueue("Order-A");
        doublyQ.enqueue("Order-B");
        System.out.println("DoublyLinkedQueue: " + doublyQ + " | dequeue=" + doublyQ.dequeue());

        System.out.println("\n--- 3. MinPriorityQueue (Heap-Backed Ordering) ---");
        QueueADT<Integer> priorities = new MinPriorityQueue<>();
        int[] incoming = { 40, 15, 30, 5, 25 };
        for (int i = 0; i < incoming.length; i++) {
            priorities.enqueue(incoming[i]);
        }
        System.out.print("Dequeue order    : ");
        while (!priorities.isEmpty()) {
            System.out.print(priorities.dequeue());
            if (!priorities.isEmpty()) {
                System.out.print(" -> ");
            }
        }
        System.out.println();

        System.out.println("\n--- 4. PalindromeChecker (Stack + Queue) ---");
        System.out.println("  'level'           -> exact=" + PalindromeChecker.isPalindrome("level"));
        System.out.println("  'mataram'         -> exact=" + PalindromeChecker.isPalindrome("mataram"));
        System.out.println("  'Kasur ini rusak' -> normalized=" + PalindromeChecker.isPalindromeNormalized("Kasur ini rusak"));

        System.out.println("\n--- 5. Empty Queue Guard ---");
        QueueADT<String> empty = new DoublyLinkedQueue<>();
        try {
            empty.front();
        } catch (EmptyCollectionException ex) {
            System.out.println("Guard caught     : " + ex.getMessage());
        }
    }
}
