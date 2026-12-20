import dsa.algo.Searching;
import dsa.algo.Sorting;
import dsa.core.Comparator;
import dsa.core.Iterator;
import dsa.core.List;
import dsa.graph.Graph;
import dsa.linear.CircularLinkedList;
import dsa.linear.DoublyLinkedList;
import dsa.linear.DynamicArray;
import dsa.linear.SinglyLinkedList;
import dsa.stackqueue.Queue;
import dsa.stackqueue.Stack;
import dsa.tree.BinarySearchTree;

public class TestRunner {
    private static final Comparator<Integer> INT_CMP = new Comparator<Integer>() {
        @Override
        public int compare(Integer a, Integer b) {
            return a - b;
        }
    };

    private static void assertEqual(Object expected, Object actual, String label) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new RuntimeException("FAILED [" + label + "] expected: " + expected + ", actual: " + actual);
        }
    }

    private static void testList(String name, List<Integer> list) {
        assertEqual(true, list.isEmpty(), name + " initial empty");
        list.add(20);
        list.addFirst(10);
        list.add(40);
        list.addAt(2, 30);
        assertEqual(4, list.size(), name + " size");
        assertEqual(10, list.get(0), name + " get(0)");
        assertEqual(30, list.get(2), name + " get(2)");
        assertEqual(40, list.get(3), name + " get(3)");

        list.set(2, 35);
        assertEqual(35, list.get(2), name + " set(2)");

        Iterator<Integer> it = list.iterator();
        int[] expected = {10, 20, 35, 40};
        int idx = 0;
        while (it.hasNext()) {
            assertEqual(expected[idx++], it.next(), name + " iterator");
        }
        assertEqual(4, idx, name + " iterator count");

        assertEqual(10, list.removeFirst(), name + " removeFirst");
        assertEqual(40, list.removeLast(), name + " removeLast");
        assertEqual(35, list.remove(1), name + " remove(1)");
        assertEqual(1, list.size(), name + " size after removes");
        assertEqual(20, list.get(0), name + " remaining");

        list.clear();
        assertEqual(true, list.isEmpty(), name + " clear");
        System.out.println("PASS: " + name);
    }

    private static void testStackAndQueue() {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        assertEqual(3, stack.size(), "Stack size");
        assertEqual("C", stack.peek(), "Stack peek");
        assertEqual("C", stack.pop(), "Stack pop 1");
        assertEqual("B", stack.pop(), "Stack pop 2");
        assertEqual("A", stack.pop(), "Stack pop 3");
        assertEqual(true, stack.isEmpty(), "Stack empty");
        System.out.println("PASS: Stack");

        Queue<String> queue = new Queue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        assertEqual(3, queue.size(), "Queue size");
        assertEqual("A", queue.peek(), "Queue peek");
        assertEqual("A", queue.dequeue(), "Queue dequeue 1");
        assertEqual("B", queue.dequeue(), "Queue dequeue 2");
        assertEqual("C", queue.dequeue(), "Queue dequeue 3");
        assertEqual(true, queue.isEmpty(), "Queue empty");
        System.out.println("PASS: Queue");
    }

    private static void testBinarySearchTree() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>(INT_CMP);
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            bst.insert(v);
        }
        assertEqual(7, bst.size(), "BST size");
        assertEqual(true, bst.contains(40), "BST contains 40");
        assertEqual(false, bst.contains(99), "BST contains 99");
        assertEqual(20, bst.min(), "BST min");
        assertEqual(80, bst.max(), "BST max");
        assertEqual(3, bst.height(), "BST height");

        DynamicArray<Integer> in = bst.inOrder();
        int[] expectedIn = {20, 30, 40, 50, 60, 70, 80};
        for (int i = 0; i < expectedIn.length; i++) {
            assertEqual(expectedIn[i], in.get(i), "BST inOrder[" + i + "]");
        }

        DynamicArray<Integer> pre = bst.preOrder();
        int[] expectedPre = {50, 30, 20, 40, 70, 60, 80};
        for (int i = 0; i < expectedPre.length; i++) {
            assertEqual(expectedPre[i], pre.get(i), "BST preOrder[" + i + "]");
        }

        DynamicArray<Integer> post = bst.postOrder();
        int[] expectedPost = {20, 40, 30, 60, 80, 70, 50};
        for (int i = 0; i < expectedPost.length; i++) {
            assertEqual(expectedPost[i], post.get(i), "BST postOrder[" + i + "]");
        }

        DynamicArray<Integer> level = bst.levelOrder();
        int[] expectedLevel = {50, 30, 70, 20, 40, 60, 80};
        for (int i = 0; i < expectedLevel.length; i++) {
            assertEqual(expectedLevel[i], level.get(i), "BST levelOrder[" + i + "]");
        }

        assertEqual(true, bst.remove(50), "BST remove root");
        assertEqual(false, bst.contains(50), "BST root removed");
        assertEqual(6, bst.size(), "BST size after remove");
        System.out.println("PASS: BinarySearchTree");
    }

    private static void testGraph() {
        Graph<String> g = new Graph<>();
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "D");
        g.addEdge("D", "E");

        assertEqual(5, g.vertexCount(), "Graph vertexCount");
        assertEqual(5, g.edgeCount(), "Graph edgeCount");
        assertEqual(true, g.hasEdge("B", "A"), "Graph undirected edge");

        DynamicArray<String> bfs = g.bfs("A");
        assertEqual(5, bfs.size(), "Graph BFS count");
        assertEqual("A", bfs.get(0), "Graph BFS start");

        DynamicArray<String> dfs = g.dfs("A");
        assertEqual(5, dfs.size(), "Graph DFS count");
        assertEqual("A", dfs.get(0), "Graph DFS start");

        Graph<String> spanningTree = g.buildSpanningTree("A");
        assertEqual(5, spanningTree.vertexCount(), "SpanningTree vertices");
        assertEqual(4, spanningTree.edgeCount(), "SpanningTree edges = V - 1");
        System.out.println("PASS: Graph & SpanningTree");
    }

    private static DynamicArray<Integer> makeArray(int[] src) {
        DynamicArray<Integer> arr = new DynamicArray<>(src.length);
        for (int v : src) {
            arr.add(v);
        }
        return arr;
    }

    private static void verifySorted(DynamicArray<Integer> arr, String name) {
        for (int i = 0; i < arr.size() - 1; i++) {
            if (arr.get(i) > arr.get(i + 1)) {
                throw new RuntimeException("FAILED [" + name + "] not sorted at index " + i);
            }
        }
    }

    private static void testSortingAndSearching() {
        int[] sample = {42, 7, 19, 3, 88, 19, 1, 55, 12};

        DynamicArray<Integer> a1 = makeArray(sample);
        Sorting.bubbleSort(a1, INT_CMP);
        verifySorted(a1, "BubbleSort");

        DynamicArray<Integer> a2 = makeArray(sample);
        Sorting.insertionSort(a2, INT_CMP);
        verifySorted(a2, "InsertionSort");

        DynamicArray<Integer> a3 = makeArray(sample);
        Sorting.mergeSort(a3, INT_CMP);
        verifySorted(a3, "MergeSort");

        System.out.println("PASS: Sorting (Bubble, Insertion, Merge)");

        assertEqual(3, Searching.linearSearch(a3, 12, INT_CMP), "LinearSearch found");
        assertEqual(-1, Searching.linearSearch(a3, 100, INT_CMP), "LinearSearch missing");

        assertEqual(3, Searching.binarySearch(a3, 12, INT_CMP), "BinarySearch found");
        assertEqual(-1, Searching.binarySearch(a3, 100, INT_CMP), "BinarySearch missing");

        assertEqual(3, Searching.jumpSearch(a3, 12, INT_CMP), "JumpSearch found");
        assertEqual(-1, Searching.jumpSearch(a3, 100, INT_CMP), "JumpSearch missing");

        System.out.println("PASS: Searching (Linear, Binary, Jump)");
    }

    private static void runBenchmark() {
        int n = 1000;
        DynamicArray<Integer> base = new DynamicArray<>(n);
        for (int i = n; i > 0; i--) {
            base.add(i);
        }

        DynamicArray<Integer> b1 = new DynamicArray<>(n);
        DynamicArray<Integer> b2 = new DynamicArray<>(n);
        DynamicArray<Integer> b3 = new DynamicArray<>(n);
        for (int i = 0; i < n; i++) {
            int val = base.get(i);
            b1.add(val);
            b2.add(val);
            b3.add(val);
        }

        long t1 = System.nanoTime();
        Sorting.bubbleSort(b1, INT_CMP);
        long bubbleTime = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        Sorting.insertionSort(b2, INT_CMP);
        long insertionTime = System.nanoTime() - t2;

        long t3 = System.nanoTime();
        Sorting.mergeSort(b3, INT_CMP);
        long mergeTime = System.nanoTime() - t3;

        long s1 = System.nanoTime();
        Searching.linearSearch(b3, n, INT_CMP);
        long linearTime = System.nanoTime() - s1;

        long s2 = System.nanoTime();
        Searching.binarySearch(b3, n, INT_CMP);
        long binaryTime = System.nanoTime() - s2;

        long s3 = System.nanoTime();
        Searching.jumpSearch(b3, n, INT_CMP);
        long jumpTime = System.nanoTime() - s3;

        System.out.println("--- Benchmark (N=" + n + ", worst-case reversed) ---");
        System.out.println("BubbleSort    : " + (bubbleTime / 1000) + " us");
        System.out.println("InsertionSort : " + (insertionTime / 1000) + " us");
        System.out.println("MergeSort     : " + (mergeTime / 1000) + " us");
        System.out.println("LinearSearch  : " + linearTime + " ns");
        System.out.println("BinarySearch  : " + binaryTime + " ns");
        System.out.println("JumpSearch    : " + jumpTime + " ns");
    }

    public static void main(String[] args) {
        testList("DynamicArray", new DynamicArray<>());
        testList("SinglyLinkedList", new SinglyLinkedList<>());
        testList("DoublyLinkedList", new DoublyLinkedList<>());
        testList("CircularLinkedList", new CircularLinkedList<>());
        testStackAndQueue();
        testBinarySearchTree();
        testGraph();
        testSortingAndSearching();
        runBenchmark();
        System.out.println("ALL TESTS PASSED.");
    }
}
