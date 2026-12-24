# Package `IvanLibrary.stack`

Provides two `StackADT<T>` implementations and classic stack utilities:

- `DynamicArrayStack<T>`: Cache-friendly resizable array ($O(1)$ amortized push/pop).
- `LinkedStack<T>`: Singly-linked node stack ($O(1)$ worst-case push/pop).
- `ExpressionConverter`: Balanced bracket validation (`()`, `[]`, `{}`), Infix-to-Postfix conversion (Shunting-Yard), and Postfix evaluation.
