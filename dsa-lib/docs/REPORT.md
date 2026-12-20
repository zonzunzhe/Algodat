# Technical Report — DSA-Lib

**Author:** M. Pradifta Arizona

**Student ID (NIM):** F1D02510070

**Course:** Algorithms and Data Structures

## 1. Background & Objective

`dsa-lib` was developed by M. Pradifta Arizona (`F1D02510070`) as the final project for the Algorithms and Data Structures course. The goal is to build a self-contained Java library from scratch without relying on `java.util.*`, packaged into a `.jar` file so it can be imported and reused directly during lab sessions.

## 2. Architecture & Module Integration

The library follows a layered architecture mapped directly to the course learning outcomes:

1. **Core Layer (`dsa.core`):** Defines the ADT contracts (`List<T>`, `Iterator<T>`, `Comparator<T>`) to keep the API consistent across all data structures.

2. **Linear Layer (`dsa.linear`):** Implements `DynamicArray`, `SinglyLinkedList`, `DoublyLinkedList`, and `CircularLinkedList` on top of `List<T>`.

3. **Stack & Queue Layer (`dsa.stackqueue`):** Reuses the linear structures directly—`Stack<T>` wraps `SinglyLinkedList<T>` (head operations) and `Queue<T>` wraps `DoublyLinkedList<T>` (add at tail, remove at head), keeping core operations at $O(1)$.

4. **Non-Linear Layer (`dsa.tree`, `dsa.graph`):**

   * `BinarySearchTree<T>` uses `Comparator<T>`, `Stack<T>` for iterative in-order and pre-order traversals, `Queue<T>` for level-order traversal, and `DynamicArray<T>` to store results.

   * `Graph<T>` stores vertices in `DynamicArray<T>` and adjacency lists in `DynamicArray<SinglyLinkedList<Integer>>`. It uses `Queue<T>` for BFS and Spanning Tree construction, and `Stack<T>` for DFS.

5. **Algorithm Layer (`dsa.algo`):** `Sorting` and `Searching` operate directly on the library's own `DynamicArray<T>`, `List<T>`, `Iterator<T>`, and `Comparator<T>`.

## 3. Time Complexity Analysis

### Data Structures

| Data Structure | Index Access | Add First | Add Last | Remove First | Remove Last | 
| ----- | ----- | ----- | ----- | ----- | ----- | 
| `DynamicArray` | $O(1)$ | $O(n)$ | $O(1)$ amortized | $O(n)$ | $O(1)$ | 
| `SinglyLinkedList` | $O(n)$ | $O(1)$ | $O(1)$ | $O(1)$ | $O(n)$ | 
| `DoublyLinkedList` | $O(n)$ | $O(1)$ | $O(1)$ | $O(1)$ | $O(1)$ | 
| `CircularLinkedList` | $O(n)$ | $O(1)$ | $O(1)$ | $O(1)$ | $O(n)$ | 
| `Stack` | — | $O(1)$ (`push`) | — | $O(1)$ (`pop`) | — | 
| `Queue` | — | — | $O(1)$ (`enqueue`) | $O(1)$ (`dequeue`) | — | 

* **`BinarySearchTree`:** `insert`, `contains`, and `remove` run in $O(\log n)$ on average and $O(n)$ in the worst case (skewed tree). All traversals run in $O(n)$.

* **`Graph`:** `bfs`, `dfs`, and `buildSpanningTree` run in $O(V + E)$.

### Sorting & Searching Algorithms

| Algorithm | Best Case | Average Case | Worst Case | Space | 
| ----- | ----- | ----- | ----- | ----- | 
| Bubble Sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | 
| Insertion Sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | 
| Merge Sort | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | 
| Linear Search | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ | 
| Jump Search | $O(1)$ | $O(\sqrt{n})$ | $O(\sqrt{n})$ | $O(1)$ | 
| Binary Search | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(1)$ | 

## 4. Testing & Evaluation

All functional tests and benchmarks were executed via `test/TestRunner.java` without external testing frameworks:

* **Unit & Integration Tests:** Verified all list operations, LIFO/FIFO behavior, BST root deletion, the $\vert{}E\vert{} = \vert{}V\vert{} - 1$ property of `Graph.buildSpanningTree()`, and correctness of all sorting and searching algorithms.

* **Benchmark (**$N = 1000$**, worst-case reversed array):** Merge Sort consistently outperforms Bubble Sort and Insertion Sort on reversed input. On sorted data, Binary Search achieves the fastest lookup, followed by Jump Search and Linear Search.

*Report prepared by M. Pradifta Arizona (F1D02510070).*