# API Documentation — DSA-Lib

**Author:** M. Pradifta Arizona  
**Student ID (NIM):** F1D02510070  

All classes live under the `dsa` package and do not import any built-in `java.util.*` collections.

---

## 1. `dsa.core`

### `Iterator<T>`
Custom iteration contract for traversing elements in a data structure.
* `boolean hasNext()` — returns `true` if there is another element to visit.
* `T next()` — returns the next element and moves the cursor forward.

### `Comparator<T>`
Custom comparison contract for two objects of type `T`.
* `int compare(T a, T b)` — returns `< 0` if `a < b`, `0` if equal, `> 0` if `a > b`.

### `List<T>`
Abstract Data Type (ADT) contract for linear lists.
* `void add(T element)` — appends an element to the end.
* `void addFirst(T element)` — inserts an element at the beginning.
* `void addAt(int index, T element)` — inserts an element at a specific index.
* `T get(int index)` — returns the element at the given index.
* `void set(int index, T element)` — replaces the element at the given index.
* `T remove(int index)` — removes and returns the element at the given index.
* `T removeFirst()` — removes the first element.
* `T removeLast()` — removes the last element.
* `int size()` — returns the number of elements.
* `boolean isEmpty()` — returns `true` if the list is empty.
* `void clear()` — removes all elements.
* `Iterator<T> iterator()` — returns an iterator for traversal.

---

## 2. `dsa.linear`

All four classes below implement `List<T>` and were designed by M. Pradifta Arizona (`F1D02510070`) to serve as the foundation for higher-level structures:
* **`DynamicArray<T>`** — resizable array backed by `Object[]` with automatic capacity doubling. Constructors: `DynamicArray()`, `DynamicArray(int initialCapacity)`.
* **`SinglyLinkedList<T>`** — one-way linked list with `head` and `tail` pointers.
* **`DoublyLinkedList<T>`** — two-way linked list (`prev` and `next`) that searches from the closer end.
* **`CircularLinkedList<T>`** — circular linked list with a `tail` pointer (`tail.next` points to `head`).

---

## 3. `dsa.stackqueue`

### `Stack<T>` (backed by `SinglyLinkedList<T>`)
* `void push(T element)` — pushes an element onto the top of the stack ($O(1)$).
* `T pop()` — removes and returns the top element ($O(1)$).
* `T peek()` — returns the top element without removing it ($O(1)$).
* `int size()`, `boolean isEmpty()`, `void clear()`, `Iterator<T> iterator()`.

### `Queue<T>` (backed by `DoublyLinkedList<T>`)
* `void enqueue(T element)` — adds an element to the back of the queue ($O(1)$).
* `T dequeue()` — removes and returns the front element ($O(1)$).
* `T peek()` — returns the front element without removing it ($O(1)$).
* `int size()`, `boolean isEmpty()`, `void clear()`, `Iterator<T> iterator()`.

---

## 4. `dsa.tree`

### `BinarySearchTree<T>`
Constructor: `BinarySearchTree(Comparator<T> comparator)`.
* `void insert(T value)` — inserts a value (duplicates are ignored).
* `boolean contains(T value)` — checks whether a value exists in the tree.
* `boolean remove(T value)` — removes a value (handles 0, 1, or 2 children).
* `T min()` / `T max()` — returns the minimum or maximum value.
* `int height()` — computes the height of the tree.
* `DynamicArray<T> inOrder()` — iterative in-order traversal (uses `Stack`).
* `DynamicArray<T> preOrder()` — iterative pre-order traversal (uses `Stack`).
* `DynamicArray<T> postOrder()` — recursive post-order traversal.
* `DynamicArray<T> levelOrder()` — level-order traversal (uses `Queue`).
* `int size()`, `boolean isEmpty()`, `void clear()`.

---

## 5. `dsa.graph`

### `Graph<T>`
Adjacency list representation using `DynamicArray<T>` and `DynamicArray<SinglyLinkedList<Integer>>`.
Constructors: `Graph()` (undirected), `Graph(boolean directed)`.
* `void addVertex(T vertex)` — adds a new vertex.
* `void addEdge(T from, T to)` — adds an edge (automatically adds vertices if missing).
* `boolean hasVertex(T vertex)` / `boolean hasEdge(T from, T to)`.
* `DynamicArray<T> getNeighbors(T vertex)` — returns the list of adjacent vertices.
* `DynamicArray<T> bfs(T start)` — Breadth-First Search traversal (uses `Queue`).
* `DynamicArray<T> dfs(T start)` — Depth-First Search traversal (uses `Stack`).
* `Graph<T> buildSpanningTree(T start)` — builds a directed Spanning Tree from the start vertex using BFS.
* `int vertexCount()`, `int edgeCount()`, `boolean isDirected()`.

---

## 6. `dsa.algo`

### `Sorting`
All methods sort in-place on `DynamicArray<T>` using `Comparator<T>`:
* `static <T> void bubbleSort(DynamicArray<T> list, Comparator<T> comparator)`
* `static <T> void insertionSort(DynamicArray<T> list, Comparator<T> comparator)`
* `static <T> void mergeSort(DynamicArray<T> list, Comparator<T> comparator)`

### `Searching`
Returns the index of the element if found, or `-1` if not found:
* `static <T> int linearSearch(List<T> list, T target, Comparator<T> comparator)` — works on any `List<T>` implementation.
* `static <T> int binarySearch(DynamicArray<T> list, T target, Comparator<T> comparator)` — requires sorted data.
* `static <T> int jumpSearch(DynamicArray<T> list, T target, Comparator<T> comparator)` — requires sorted data.

---
*API Reference compiled by M. Pradifta Arizona — F1D02510070.*