package IvanLibrary.demo;

/**
 * Combined showcase launcher that executes every standalone module demo in sequence.
 * You can also run any module demo directly, e.g. {@code java -cp bin IvanLibrary.demo.GraphDemo}.
 */
public class LibraryDemo {

    public static void main(String[] args) {
        LinkedListDemo.run();
        System.out.println();
        StackDemo.run();
        System.out.println();
        QueueDemo.run();
        System.out.println();
        SortingDemo.run();
        System.out.println();
        TreeDemo.run();
        System.out.println();
        GraphDemo.run();
    }
}
