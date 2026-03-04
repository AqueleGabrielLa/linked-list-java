package list;

public interface LinkedList<T> {
	boolean isEmpty();
    int size();
    T search(T element);
    void addFirst(T element);
    void addLast(T element);
    T remove(T element);
    T removeFirst();
    T removeLast();
    Object[] toArray();
}
