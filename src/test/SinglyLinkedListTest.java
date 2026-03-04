package test;

import list.LinkedList;
import list.SinglyLinkedList;

public class SinglyLinkedListTest extends LinkedListTest{

	@Override
    protected LinkedList<Integer> createList() {
        return new SinglyLinkedList<>();
    }
	
}
