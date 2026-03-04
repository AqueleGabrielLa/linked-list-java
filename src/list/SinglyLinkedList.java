package list;

public class SinglyLinkedList<T> implements LinkedList<T> {
	
	private Node<T> head;
    private int size;
	
	class Node<T> {
	    T data;
	    Node<T> next;

	    Node(T data) {
	        this.data = data;
	    }
	}

	@Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
    
    @Override
	public T search(T element) {
		Node<T> current = head;

        while (current != null) {
            if (current.data.equals(element)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
	}

	@Override
	public void addFirst(T element) {
		Node<T> newNode = new Node<>(element);
        newNode.next = head;
        head = newNode;
        size++;
	}

	@Override
	public void addLast(T element) {
		Node<T> newNode = new Node<>(element);

        if (isEmpty()) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        size++;
	}
	
	@Override
	public T remove(T element) {
		if (isEmpty()) return null;

        if (head.data.equals(element)) {
            T removed = head.data;
            head = head.next;
            size--;
            return removed;
        }
        
        Node<T> current = head;

        while (current.next != null) {
            if (current.next.data.equals(element)) {
                T removed = current.next.data;
                current.next = current.next.next;
                size--;
                return removed;
            }
            current = current.next;
        }

        return null;
	}

	@Override
	public T removeFirst() {
		if (isEmpty()) return null;

        T removed = head.data;
        head = head.next;
        size--;
        return removed;
	}

	@Override
	public T removeLast() {
		if (isEmpty()) return null;

        if (head.next == null) {
            T removed = head.data;
            head = null;
            size--;
            return removed;
        }

        Node<T> current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        T removed = current.next.data;
        current.next = null;
        size--;
        return removed;
	}

	@Override
	public Object[] toArray() {
		Object[] array = new Object[size];
        Node<T> current = head;
        int i = 0;

        while (current != null) {
            array[i++] = current.data;
            current = current.next;
        }

        return array;
	}
	
	@Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;

        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }
	
}
