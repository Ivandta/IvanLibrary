# Package `IvanLibrary.test`

Contains `TestRunner.java`, a zero-dependency automated verification and benchmarking suite covering all modules in **IvanLibrary**.

## Compile & Run Tests (from repository root)

```bash
javac -d bin exceptions/*.java adt/*.java linkedlist/*.java stack/*.java queue/*.java sorting/*.java tree/*.java graph/*.java test/*.java
java -cp bin IvanLibrary.test.TestRunner
```
