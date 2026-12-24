# Package `IvanLibrary.demo`

Contains standalone executable demos for each module in **IvanLibrary**, plus `LibraryDemo` to run all demos together.

## Compile First (from repository root)

```bash
javac -d bin exceptions/*.java adt/*.java linkedlist/*.java stack/*.java queue/*.java sorting/*.java tree/*.java graph/*.java demo/*.java
```

## Running Individual Demos

```bash
java -cp bin IvanLibrary.demo.LinkedListDemo
java -cp bin IvanLibrary.demo.StackDemo
java -cp bin IvanLibrary.demo.QueueDemo
java -cp bin IvanLibrary.demo.SortingDemo
java -cp bin IvanLibrary.demo.TreeDemo
java -cp bin IvanLibrary.demo.GraphDemo
```

## Running All Demos Together

```bash
java -cp bin IvanLibrary.demo.LibraryDemo
```
