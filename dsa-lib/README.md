# DSA-Lib (Java From Scratch)

**Author:** M. Pradifta Arizona  
**Student ID (NIM):** F1D02510070  

A Java Data Structures and Algorithms library built completely from scratch without using `java.util.*`. All modules are connected based on the course learning outcomes and can be packaged into a `.jar` file for direct use during lab sessions.

## Project Structure

```text
dsa-lib/
├── src/dsa/
│   ├── core/          # Base ADT contracts (Iterator, Comparator, List)
│   ├── linear/        # DynamicArray, SinglyLinkedList, DoublyLinkedList, CircularLinkedList
│   ├── stackqueue/    # Stack (SinglyLinkedList-based), Queue (DoublyLinkedList-based)
│   ├── tree/          # BinarySearchTree (uses Comparator, Stack, Queue, DynamicArray)
│   ├── graph/         # Graph & Spanning Tree (uses DynamicArray, SinglyLinkedList, Stack, Queue)
│   └── algo/          # Sorting (Bubble, Insertion, Merge) & Searching (Linear, Binary, Jump)
├── test/
│   └── TestRunner.java
└── docs/
    ├── API.md         # Complete API documentation
    └── REPORT.md      # Technical report & complexity analysis
```

## How to Compile & Run Tests

Run the following commands from the `dsa-lib/` root directory:

```bash
mkdir out
javac -d out src/dsa/core/*.java src/dsa/linear/*.java src/dsa/stackqueue/*.java src/dsa/tree/*.java src/dsa/graph/*.java src/dsa/algo/*.java test/TestRunner.java
java -cp out TestRunner
```

## Packaging into `.jar` (Lab-Ready)

1. Compile only the library source files (without `test/`):
   ```bash
   mkdir build
   javac -d build src/dsa/core/*.java src/dsa/linear/*.java src/dsa/stackqueue/*.java src/dsa/tree/*.java src/dsa/graph/*.java src/dsa/algo/*.java
   ```
2. Package into `dsa-lib.jar`:
   ```bash
   jar cf dsa-lib.jar -C build .
   ```
3. Use `dsa-lib.jar` in a lab program (for example, `MainPraktikum.java`):
   ```bash
   javac -cp dsa-lib.jar MainPraktikum.java
   java -cp ".;dsa-lib.jar" MainPraktikum
   ```
   *(On Linux/macOS, replace `;` with `:` in `-cp .:dsa-lib.jar`)*

## Quick Usage Example

```java
import dsa.algo.Searching;
import dsa.algo.Sorting;
import dsa.core.Comparator;
import dsa.linear.DynamicArray;

public class MainPraktikum {
    public static void main(String[] args) {
        DynamicArray<Integer> data = new DynamicArray<>();
        data.add(30);
        data.add(10);
        data.add(20);

        Comparator<Integer> asc = (a, b) -> a - b;
        Sorting.mergeSort(data, asc);
        int idx = Searching.binarySearch(data, 20, asc);
        System.out.println("Index of 20: " + idx);
    }
}
```

---
*Maintained by M. Pradifta Arizona (F1D02510070) for the Algorithms and Data Structures Final Project.*