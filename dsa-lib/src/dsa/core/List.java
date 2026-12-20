package dsa.core;

public interface List<T> {
    void add(T element);
    void addFirst(T element);
    void addAt(int index, T element);
    T get(int index);
    void set(int index, T element);
    T remove(int index);
    T removeFirst();
    T removeLast();
    int size();
    boolean isEmpty();
    void clear();
    Iterator<T> iterator();
}
