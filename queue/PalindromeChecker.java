package IvanLibrary.queue;

import IvanLibrary.adt.QueueADT;
import IvanLibrary.adt.StackADT;
import IvanLibrary.stack.DynamicArrayStack;

/**
 * Classic Queue + Stack application for verifying palindromes.
 * Reverses character order using {@link DynamicArrayStack} while preserving
 * forward order in {@link CircularArrayQueue}, then compares both sequences.
 */
public final class PalindromeChecker {

    private PalindromeChecker() {
        // Utility class
    }

    /**
     * Checks whether the exact character sequence is a palindrome (case-sensitive).
     *
     * @param text string to check
     * @return {@code true} if {@code text} reads identically forwards and backwards
     */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Input text cannot be null.");
        }
        StackADT<Character> stack = new DynamicArrayStack<>();
        QueueADT<Character> queue = new CircularArrayQueue<>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }

        while (!queue.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether the input is a palindrome while ignoring case, spaces,
     * and non-alphanumeric punctuation (e.g., {@code "Kasur ini rusak"}).
     *
     * @param text phrase or sentence to check
     * @return {@code true} if the normalized alphanumeric sequence is a palindrome
     */
    public static boolean isPalindromeNormalized(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Input text cannot be null.");
        }
        StackADT<Character> stack = new DynamicArrayStack<>();
        QueueADT<Character> queue = new CircularArrayQueue<>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                char normalized = Character.toLowerCase(ch);
                stack.push(normalized);
                queue.enqueue(normalized);
            }
        }

        while (!queue.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) {
                return false;
            }
        }
        return true;
    }
}
