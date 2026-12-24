package IvanLibrary.demo;

import IvanLibrary.adt.StackADT;
import IvanLibrary.exceptions.EmptyCollectionException;
import IvanLibrary.stack.DynamicArrayStack;
import IvanLibrary.stack.ExpressionConverter;
import IvanLibrary.stack.LinkedStack;

/**
 * Standalone demonstration for the IvanLibrary.stack module.
 */
public class StackDemo {

    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=========================================================");
        System.out.println("  DEMO: STACK MODULE (Array, Linked & Expression)        ");
        System.out.println("=========================================================");

        System.out.println("\n--- 1. DynamicArrayStack (Undo History & Auto-Resize) ---");
        DynamicArrayStack<String> history = new DynamicArrayStack<>(2);
        history.push("Open File");
        history.push("Write Header");
        System.out.println("Before growth    : " + history + " (cap=" + history.capacity() + ")");
        history.push("Add Diagram");
        System.out.println("After growth     : " + history + " (cap=" + history.capacity() + ")");
        System.out.println("Undo (pop)       : " + history.pop());

        System.out.println("\n--- 2. LinkedStack (O(1) Node-Backed LIFO) ---");
        StackADT<Integer> linked = new LinkedStack<>();
        linked.push(100);
        linked.push(200);
        linked.push(300);
        System.out.println("LinkedStack      : " + linked);
        System.out.println("Popped           : " + linked.pop() + " -> " + linked);

        System.out.println("\n--- 3. Bracket Matching ((), [], {}) ---");
        String[] bracketSamples = { "{x + (y - [a + b])}", "{x + (y - [a + b)]}", "((3 + 4) * 2)" };
        for (int i = 0; i < bracketSamples.length; i++) {
            System.out.println("  " + bracketSamples[i] + " -> balanced="
                    + ExpressionConverter.isBalancedParentheses(bracketSamples[i]));
        }

        System.out.println("\n--- 4. ExpressionConverter (Infix -> Postfix & Eval) ---");
        String[] expressions = {
            "(3 + 4) * 2 - 6 / 3",
            "6 - (2 + 3) * 3",
            "2 ^ 3 ^ 2"
        };
        for (int i = 0; i < expressions.length; i++) {
            String infix = expressions[i];
            String postfix = ExpressionConverter.infixToPostfix(infix);
            double value = ExpressionConverter.evaluatePostfix(postfix);
            System.out.println("Infix   : " + infix);
            System.out.println("Postfix : " + postfix + "  =>  Result = " + value);
        }

        System.out.println("\n--- 5. Empty Stack Guard ---");
        StackADT<Integer> empty = new DynamicArrayStack<>();
        try {
            empty.pop();
        } catch (EmptyCollectionException ex) {
            System.out.println("Guard caught     : " + ex.getMessage());
        }
    }
}
