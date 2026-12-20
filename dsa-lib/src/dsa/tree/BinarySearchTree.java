package dsa.tree;

import dsa.core.Comparator;
import dsa.linear.DynamicArray;
import dsa.stackqueue.Queue;
import dsa.stackqueue.Stack;

public class BinarySearchTree<T> {
    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> root;
    private int size;
    private final Comparator<T> comparator;

    public BinarySearchTree(Comparator<T> comparator) {
        this.comparator = comparator;
        this.root = null;
        this.size = 0;
    }

    public void insert(T value) {
        if (root == null) {
            root = new Node<>(value);
            size++;
            return;
        }
        Node<T> current = root;
        while (true) {
            int cmp = comparator.compare(value, current.data);
            if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node<>(value);
                    size++;
                    return;
                }
                current = current.left;
            } else if (cmp > 0) {
                if (current.right == null) {
                    current.right = new Node<>(value);
                    size++;
                    return;
                }
                current = current.right;
            } else {
                return;
            }
        }
    }

    public boolean contains(T value) {
        Node<T> current = root;
        while (current != null) {
            int cmp = comparator.compare(value, current.data);
            if (cmp == 0) {
                return true;
            }
            current = (cmp < 0) ? current.left : current.right;
        }
        return false;
    }

    public boolean remove(T value) {
        int before = size;
        root = removeNode(root, value);
        return size < before;
    }

    private Node<T> removeNode(Node<T> node, T value) {
        if (node == null) {
            return null;
        }
        int cmp = comparator.compare(value, node.data);
        if (cmp < 0) {
            node.left = removeNode(node.left, value);
        } else if (cmp > 0) {
            node.right = removeNode(node.right, value);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            Node<T> successor = findMinNode(node.right);
            node.data = successor.data;
            node.right = removeNode(node.right, successor.data);
        }
        return node;
    }

    private Node<T> findMinNode(Node<T> node) {
        Node<T> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public T min() {
        if (isEmpty()) {
            throw new IllegalStateException("Tree is empty");
        }
        return findMinNode(root).data;
    }

    public T max() {
        if (isEmpty()) {
            throw new IllegalStateException("Tree is empty");
        }
        Node<T> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public int height() {
        return computeHeight(root);
    }

    private int computeHeight(Node<T> node) {
        if (node == null) {
            return 0;
        }
        int leftH = computeHeight(node.left);
        int rightH = computeHeight(node.right);
        return 1 + (leftH > rightH ? leftH : rightH);
    }

    public DynamicArray<T> inOrder() {
        DynamicArray<T> result = new DynamicArray<>();
        Stack<Node<T>> stack = new Stack<>();
        Node<T> current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.data);
            current = current.right;
        }
        return result;
    }

    public DynamicArray<T> preOrder() {
        DynamicArray<T> result = new DynamicArray<>();
        if (root == null) {
            return result;
        }
        Stack<Node<T>> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node<T> current = stack.pop();
            result.add(current.data);
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }
        return result;
    }

    public DynamicArray<T> postOrder() {
        DynamicArray<T> result = new DynamicArray<>();
        postOrderHelper(root, result);
        return result;
    }

    private void postOrderHelper(Node<T> node, DynamicArray<T> result) {
        if (node == null) {
            return;
        }
        postOrderHelper(node.left, result);
        postOrderHelper(node.right, result);
        result.add(node.data);
    }

    public DynamicArray<T> levelOrder() {
        DynamicArray<T> result = new DynamicArray<>();
        if (root == null) {
            return result;
        }
        Queue<Node<T>> queue = new Queue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            result.add(current.data);
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return result;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }
}
