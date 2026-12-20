package dsa.stackqueue;

import dsa.core.Iterator;
import dsa.linear.SinglyLinkedList;

public class Stack<T> {
    private final SinglyLinkedList<T> list;

    public Stack() {
        this.list = new SinglyLinkedList<>();
    }

    public void push(T element) {
        list.addFirst(element);
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return list.removeFirst();
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return list.get(0);
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void clear() {
        list.clear();
    }

    public Iterator<T> iterator() {
        return list.iterator();
    }
}
