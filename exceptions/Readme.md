# Package `IvanLibrary.exceptions`

Provides custom unchecked domain exceptions used across **IvanLibrary** for defensive runtime validation:

- **`EmptyCollectionException(String collectionName)`**: Thrown when removing or inspecting elements from an empty list, stack, queue, binary heap, or binary search tree.
- **`ElementNotFoundException(String message)`**: Thrown when a requested element or vertex cannot be located in a collection.

- **Complete API Specification:** [docs/API_REFERENCE.md](../docs/API_REFERENCE.md)
