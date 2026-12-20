package dsa.graph;

import dsa.core.Iterator;
import dsa.linear.DynamicArray;
import dsa.linear.SinglyLinkedList;
import dsa.stackqueue.Queue;
import dsa.stackqueue.Stack;

public class Graph<T> {
    private final boolean directed;
    private final DynamicArray<T> vertices;
    private final DynamicArray<SinglyLinkedList<Integer>> adjacency;
    private int edgeCount;

    public Graph() {
        this(false);
    }

    public Graph(boolean directed) {
        this.directed = directed;
        this.vertices = new DynamicArray<>();
        this.adjacency = new DynamicArray<>();
        this.edgeCount = 0;
    }

    private int indexOf(T vertex) {
        for (int i = 0; i < vertices.size(); i++) {
            T current = vertices.get(i);
            if (current == null ? vertex == null : current.equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    private boolean listContains(SinglyLinkedList<Integer> list, int value) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == value) {
                return true;
            }
        }
        return false;
    }

    public void addVertex(T vertex) {
        if (indexOf(vertex) != -1) {
            return;
        }
        vertices.add(vertex);
        adjacency.add(new SinglyLinkedList<>());
    }

    public void addEdge(T from, T to) {
        if (indexOf(from) == -1) {
            addVertex(from);
        }
        if (indexOf(to) == -1) {
            addVertex(to);
        }
        int u = indexOf(from);
        int v = indexOf(to);
        if (!listContains(adjacency.get(u), v)) {
            adjacency.get(u).add(v);
            edgeCount++;
        }
        if (!directed && u != v && !listContains(adjacency.get(v), u)) {
            adjacency.get(v).add(u);
        }
    }

    public boolean hasVertex(T vertex) {
        return indexOf(vertex) != -1;
    }

    public boolean hasEdge(T from, T to) {
        int u = indexOf(from);
        int v = indexOf(to);
        if (u == -1 || v == -1) {
            return false;
        }
        return listContains(adjacency.get(u), v);
    }

    public DynamicArray<T> getNeighbors(T vertex) {
        int u = indexOf(vertex);
        if (u == -1) {
            throw new IllegalArgumentException("Vertex not found: " + vertex);
        }
        DynamicArray<T> neighbors = new DynamicArray<>();
        Iterator<Integer> it = adjacency.get(u).iterator();
        while (it.hasNext()) {
            neighbors.add(vertices.get(it.next()));
        }
        return neighbors;
    }

    public DynamicArray<T> bfs(T start) {
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            throw new IllegalArgumentException("Start vertex not found: " + start);
        }
        boolean[] visited = new boolean[vertices.size()];
        DynamicArray<T> order = new DynamicArray<>();
        Queue<Integer> queue = new Queue<>();

        visited[startIdx] = true;
        queue.enqueue(startIdx);

        while (!queue.isEmpty()) {
            int u = queue.dequeue();
            order.add(vertices.get(u));
            Iterator<Integer> it = adjacency.get(u).iterator();
            while (it.hasNext()) {
                int v = it.next();
                if (!visited[v]) {
                    visited[v] = true;
                    queue.enqueue(v);
                }
            }
        }
        return order;
    }

    public DynamicArray<T> dfs(T start) {
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            throw new IllegalArgumentException("Start vertex not found: " + start);
        }
        boolean[] visited = new boolean[vertices.size()];
        DynamicArray<T> order = new DynamicArray<>();
        Stack<Integer> stack = new Stack<>();

        stack.push(startIdx);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            order.add(vertices.get(u));

            DynamicArray<Integer> neighbors = new DynamicArray<>();
            Iterator<Integer> it = adjacency.get(u).iterator();
            while (it.hasNext()) {
                neighbors.add(it.next());
            }
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int v = neighbors.get(i);
                if (!visited[v]) {
                    stack.push(v);
                }
            }
        }
        return order;
    }

    public Graph<T> buildSpanningTree(T start) {
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            throw new IllegalArgumentException("Start vertex not found: " + start);
        }
        Graph<T> tree = new Graph<>(true);
        boolean[] visited = new boolean[vertices.size()];
        Queue<Integer> queue = new Queue<>();

        visited[startIdx] = true;
        tree.addVertex(vertices.get(startIdx));
        queue.enqueue(startIdx);

        while (!queue.isEmpty()) {
            int u = queue.dequeue();
            Iterator<Integer> it = adjacency.get(u).iterator();
            while (it.hasNext()) {
                int v = it.next();
                if (!visited[v]) {
                    visited[v] = true;
                    tree.addEdge(vertices.get(u), vertices.get(v));
                    queue.enqueue(v);
                }
            }
        }
        return tree;
    }

    public int vertexCount() {
        return vertices.size();
    }

    public int edgeCount() {
        return edgeCount;
    }

    public boolean isDirected() {
        return directed;
    }
}
