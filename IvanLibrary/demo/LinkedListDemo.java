package IvanLibrary.demo;

import IvanLibrary.adt.ListADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.linkedlist.CircularLinkedList;
import IvanLibrary.linkedlist.DoublyLinkedList;
import IvanLibrary.linkedlist.SinglyLinkedList;

/**
 * Standalone demonstration for the IvanLibrary.linkedlist module.
 */
public class LinkedListDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: LINKED LIST MODULE (Doubly, Singly & Circular)   ");
        System.out.println("=========================================================");

        System.out.println("\n--- 1. DoublyLinkedList Operations ---");
        DoublyLinkedList<String> route = new DoublyLinkedList<>();
        route.addLast("Mataram");
        route.addLast("Praya");
        route.addFirst("Senggigi");
        route.addAt(2, "Selong");
        System.out.println("Initial list     : " + route);
        System.out.println("Element at idx 2 : " + route.get(2));
        route.reverse();
        System.out.println("After reverse()  : " + route);
        route.remove("Praya");
        System.out.println("Remove 'Praya'   : " + route + " (size=" + route.size() + ")");

        System.out.println("\n--- 2. SinglyLinkedList Operations ---");
        SinglyLinkedList<Integer> numbers = new SinglyLinkedList<>();
        numbers.addLast(10);
        numbers.addLast(30);
        numbers.addFirst(5);
        numbers.addAt(2, 20);
        System.out.println("Initial singly   : " + numbers);
        numbers.reverse();
        System.out.println("After reverse()  : " + numbers);

        System.out.println("\n--- 3. CircularLinkedList (Round-Robin Rotation) ---");
        CircularLinkedList<String> roundRobin = new CircularLinkedList<>();
        roundRobin.addLast("Process-A");
        roundRobin.addLast("Process-B");
        roundRobin.addLast("Process-C");
        System.out.println("Initial cycle    : " + roundRobin);
        roundRobin.rotate();
        System.out.println("After 1 rotate() : " + roundRobin);
        roundRobin.reverse();
        System.out.println("After reverse()  : " + roundRobin);

        System.out.println("\n--- 4. Empty Collection Guard ---");
        ListADT<String> empty = new CircularLinkedList<>();
        try {
            empty.removeFirst();
        } catch (EmptyCollectionException ex) {
            System.out.println("Guard caught     : " + ex.getMessage());
        }
    }
}
