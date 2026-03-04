package test;

import list.DoublyLinkedList;
import list.LinkedList;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DoublyLinkedListTest extends LinkedListTest{
	
	@Override
    protected LinkedList<Integer> createList() {
        return new DoublyLinkedList<>();
    }

}