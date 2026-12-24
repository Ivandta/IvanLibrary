package IvanLibrary.stack;

import IvanLibrary.adt.StackADT;

/**
 * Classic Stack applications:
 * <ul>
 *   <li>Balanced delimiter / bracket checking for {@code ()}, {@code []}, and {@code {}}</li>
 *   <li>Arithmetic Infix-to-Postfix conversion (Dijkstra's Shunting-Yard rules)</li>
 *   <li>Numeric Postfix expression evaluation</li>
 * </ul>
 */
public final class ExpressionConverter {

    private ExpressionConverter() {
        // Utility class
    }

    /**
     * Checks whether all opening and closing brackets ({@code ()}, {@code []}, {@code {}})
     * in the given expression are properly matched and nested.
     *
     * @param expression the expression or text to validate
     * @return {@code true} if all brackets are balanced, {@code false} otherwise
     */
    public static boolean isBalancedParentheses(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression cannot be null.");
        }
        StackADT<Character> stack = new DynamicArrayStack<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty() || !matchesBracket(stack.pop(), ch)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * Converts a space-optional infix expression (e.g., {@code "(3 + 4) * 2 - 5"})
     * into a space-delimited postfix expression (e.g., {@code "3 4 + 2 * 5 -"}).
     *
     * @param infix the infix expression string
     * @return space-separated postfix expression
     */
    public static String infixToPostfix(String infix) {
        if (infix == null || infix.trim().isEmpty()) {
            throw new IllegalArgumentException("Infix expression cannot be null or empty.");
        }

        StackADT<Character> operators = new DynamicArrayStack<>();
        StringBuilder output = new StringBuilder();
        int n = infix.length();

        for (int i = 0; i < n; i++) {
            char ch = infix.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }

            // Read multi-character operand (number or variable identifier)
            if (Character.isLetterOrDigit(ch) || ch == '.') {
                if (output.length() > 0) {
                    output.append(' ');
                }
                while (i < n && (Character.isLetterOrDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    output.append(infix.charAt(i));
                    i++;
                }
                i--; // Step back one index because the for-loop increments i
            } else if (ch == '(') {
                operators.push(ch);
            } else if (ch == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    appendToken(output, operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched closing parenthesis in expression.");
                }
                operators.pop(); // Discard matching '('
            } else if (isOperator(ch)) {
                while (!operators.isEmpty() && isOperator(operators.peek())) {
                    char topOp = operators.peek();
                    int topPrec = precedence(topOp);
                    int currPrec = precedence(ch);
                    if (topPrec > currPrec || (topPrec == currPrec && !isRightAssociative(ch))) {
                        appendToken(output, operators.pop());
                    } else {
                        break;
                    }
                }
                operators.push(ch);
            } else {
                throw new IllegalArgumentException("Unsupported character in expression: " + ch);
            }
        }

        while (!operators.isEmpty()) {
            char topOp = operators.pop();
            if (topOp == '(') {
                throw new IllegalArgumentException("Mismatched opening parenthesis in expression.");
            }
            appendToken(output, topOp);
        }

        return output.toString();
    }

    /**
     * Evaluates a space-delimited numeric postfix expression.
     *
     * @param postfix space-separated postfix expression (e.g., {@code "3 4 + 2 *"})
     * @return computed double result
     */
    public static double evaluatePostfix(String postfix) {
        if (postfix == null || postfix.trim().isEmpty()) {
            throw new IllegalArgumentException("Postfix expression cannot be null or empty.");
        }

        StackADT<Double> values = new LinkedStack<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (token.length() == 1 && isOperator(token.charAt(0))) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: insufficient operands.");
                }
                double right = values.pop();
                double left = values.pop();
                values.push(applyOperator(left, right, token.charAt(0)));
            } else {
                values.push(Double.parseDouble(token));
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: leftover operands.");
        }
        return values.pop();
    }

    private static boolean matchesBracket(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    private static void appendToken(StringBuilder sb, char token) {
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(token);
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }

    private static boolean isRightAssociative(char op) {
        return op == '^';
    }

    private static int precedence(char op) {
        if (op == '+' || op == '-') {
            return 1;
        }
        if (op == '*' || op == '/') {
            return 2;
        }
        if (op == '^') {
            return 3;
        }
        return 0;
    }

    private static double applyOperator(double left, double right, char op) {
        if (op == '+') {
            return left + right;
        }
        if (op == '-') {
            return left - right;
        }
        if (op == '*') {
            return left * right;
        }
        if (op == '/') {
            if (right == 0.0) {
                throw new ArithmeticException("Division by zero.");
            }
            return left / right;
        }
        if (op == '^') {
            return Math.pow(left, right);
        }
        throw new IllegalArgumentException("Unknown operator: " + op);
    }
}
