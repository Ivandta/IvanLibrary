[Home](../README.md) | [Linked List](LINKED_LIST.md) | **[Stack]** | [Queue](QUEUE.md) | [Sorting](SORTING.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [API Reference](API_REFERENCE.md)

---

# Module: `IvanLibrary.stack`

LIFO (Last-In, First-Out) stack implementations under `IvanLibrary.adt.StackADT<T>` alongside bracket matching, Infix-to-Postfix conversion, and Postfix evaluation utilities.

## Classes Overview

| Class | Role | Highlights |
| :--- | :--- | :--- |
| `DynamicArrayStack<T>` | Array-backed `StackADT<T>` | Auto-doubles on overflow, halves at $\le 25\%$ load, clears popped references for GC |
| `LinkedStack<T>` | Node-backed `StackADT<T>` | Guaranteed $O(1)$ worst-case `push`/`pop` without array reallocation |
| `ExpressionConverter` | Stack application utility | Balanced bracket validation (`()`, `[]`, `{}`), Shunting-Yard Infix-to-Postfix, and Postfix evaluation |

## Core API

| Class | Method | Description |
| :--- | :--- | :--- |
| `StackADT<T>` | `push(T)`, `pop()`, `peek()`, `size()`, `isEmpty()`, `clear()` | Standard LIFO contract (`pop`/`peek` throw `EmptyCollectionException` when empty) |
| `ExpressionConverter` | `isBalancedParentheses(String expr)` | Validates nested `()`, `[]`, and `{}` delimiters |
| `ExpressionConverter` | `infixToPostfix(String infix)` | Supports `+`, `-`, `*`, `/`, `^` (right-associative), parentheses, and multi-digit/decimal numbers |
| `ExpressionConverter` | `evaluatePostfix(String postfix)` | Evaluates a space-delimited numeric postfix expression |

## Complexity Summary

| Operation | `DynamicArrayStack` | `LinkedStack` |
| :--- | :--- | :--- |
| `push` / `pop` | $O(1)$ amortized | $O(1)$ worst-case |
| `peek`, `size`, `isEmpty` | $O(1)$ | $O(1)$ |
| `isBalancedParentheses` / `infixToPostfix` / `evaluatePostfix` | $O(n)$ time, $O(n)$ space | — |

## Usage Example

```java
import IvanLibrary.stack.ExpressionConverter;

boolean ok = ExpressionConverter.isBalancedParentheses("{x + (y - [a + b])}"); // true
String postfix = ExpressionConverter.infixToPostfix("6 - (2 + 3) * 3");       // "6 2 3 + 3 * -"
double value = ExpressionConverter.evaluatePostfix(postfix);                  // -9.0
```

## Run Demo

```bash
java -cp bin IvanLibrary.demo.StackDemo
```

### Expected Output

```text
=========================================================
  DEMO: STACK MODULE (Array, Linked & Expression)        
=========================================================

--- 1. DynamicArrayStack (Undo History & Auto-Resize) ---
Before growth    : Stack(top->bottom)[Write Header, Open File] (cap=2)
After growth     : Stack(top->bottom)[Add Diagram, Write Header, Open File] (cap=4)
Undo (pop)       : Add Diagram

--- 2. LinkedStack (O(1) Node-Backed LIFO) ---
LinkedStack      : LinkedStack(top->bottom)[300, 200, 100]
Popped           : 300 -> LinkedStack(top->bottom)[200, 100]

--- 3. Bracket Matching ((), [], {}) ---
  {x + (y - [a + b])} -> balanced=true
  {x + (y - [a + b)]} -> balanced=false
  ((3 + 4) * 2) -> balanced=true

--- 4. ExpressionConverter (Infix -> Postfix & Eval) ---
Infix   : (3 + 4) * 2 - 6 / 3
Postfix : 3 4 + 2 * 6 3 / -  =>  Result = 12.0
Infix   : 6 - (2 + 3) * 3
Postfix : 6 2 3 + 3 * -  =>  Result = -9.0
Infix   : 2 ^ 3 ^ 2
Postfix : 2 3 2 ^ ^  =>  Result = 512.0

--- 5. Empty Stack Guard ---
Guard caught     : The DynamicArrayStack is empty.
```

---

Prev: [Linked List](LINKED_LIST.md) | Next: [Queue](QUEUE.md)
