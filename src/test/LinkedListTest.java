package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import list.DoublyLinkedList;
import list.LinkedList;

public abstract class LinkedListTest {
	
	protected abstract LinkedList<Integer> createList();
	
	@Test
    void shouldStartEmpty() {
        LinkedList<Integer> list = createList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldAddElements() {
        LinkedList<Integer> list = createList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(2, list.size());
        assertEquals("[10, 20]", list.toString());
    }

    @Test
    void shouldRemoveElement() {
        LinkedList<Integer> list = createList();
        list.addLast(10);
        list.addLast(20);

        Integer removed = list.remove(10);

        assertEquals(10, removed);
        assertEquals(1, list.size());
    }
}
