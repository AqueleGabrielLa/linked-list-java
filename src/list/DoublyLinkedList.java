package list;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DoublyLinkedList<T> implements LinkedList<T>{
	
	private Node<T> head;
	private Node<T> tail;
	private int size;
	
	private static class Node<T> {
		T data;
	    Node<T> next;
	    Node<T> previous;
	    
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
		
		if(isEmpty()) return null;
		
		Node<T> left = head;
		Node<T> right = tail;
		
		while(left != null && right != null && left != right && left.previous != right) {

			if(left.data.equals(element)) { 
				return left.data;
			} 
			
			if(right.data.equals(element)) {
				return right.data;
			}

			left = left.next;
			right = right.previous;
		}
		
		return null;
	}

	@Override
	public void addFirst(T element) { 
		Node<T> newNode = new Node<>(element);
		
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		} else {
			head.previous = newNode;
			newNode.next = head;
			head = newNode;
		}
		
		size++;
	}
	
	@Override
	public void addLast(T element) {
		Node<T> newNode = new Node<>(element);
		
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		} else {
			tail.next = newNode;
			newNode.previous = tail;
			tail = newNode;
		}
		
		size++;
	}

	@Override
	public T remove(T element) {
		
		if (isEmpty()) return null;
		
		Node<T> left = head;
	    Node<T> right = tail;
		
		while(left != null && right != null && left != right && left.previous != right) {
			
			if(left.data.equals(element)) {
				return removeNode(left);
			}
			
			if(right.data.equals(element)) {
				return removeNode(right);
			}
			
			left = left.next;
			right = right.previous;
		}
		
		if (left != null && left == right && left.data.equals(element)) {
	        return removeNode(left);
	    }
	    
		return null;
	}

	private T removeNode(Node<T> node) {
		
		if(node == head) {
			return removeFirst();
		}
		
		if(node == tail) {
			return removeLast();
		}
		
		node.previous.next = node.next;
		node.next.previous = node.previous;
		
		T removedData = node.data;
		
		node.next = null;
		node.previous = null;
		
		size--;
		
		return removedData;
	}

	@Override
	public T removeFirst() { 
		
		if(isEmpty()) return null;
		
		T removedData = head.data;
		
		if(head == tail) {
			head = null;
			tail = null;
		} else {
			head = head.next;
			head.previous = null;
		} 
		
		size--;
		return removedData;
	}
	
	@Override
	public T removeLast() {
		
		if(isEmpty()) return null;
		
		T removedData = tail.data;
		
		if(head == tail) {
			head = null;
			tail = null;
		} else {
			tail = tail.previous;
			tail.next = null;
		}
		
		return removedData;
	}

	@Override
	public Object[] toArray() {
		
		Object[] array = new Object[size];
		
		Node<T> current = head;
		int index = 0;
		
		while(current != null) {
			array[index++] = current.data;
			current = current.next;
		}
		
		return array;
	}
	
	@Override
	public String toString() {
		if(isEmpty()) return "[]";
		
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		
		Node<T> current = head;
		
		while(current != null) {
			sb.append(current.data);
			
			if(current.next != null) {
				sb.append(", ");
			}
			
			current = current.next;
		}
		
		sb.append("]");
		return sb.toString();
	}
}
