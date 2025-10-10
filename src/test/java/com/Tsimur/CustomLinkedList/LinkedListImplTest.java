package com.Tsimur.CustomLinkedList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListImplTest {

    private LinkedListImpl<String> list;

    @BeforeEach
    void setUp() {
        list = new LinkedListImpl<>();
    }

    @Test
    void testAddFirstAndGetFirst() {
        list.addFirst("B");
        list.addFirst("A");

        assertEquals(2, list.size());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testAddLastAndGetLast() {
        list.addLast("A");
        list.addLast("B");

        assertEquals(2, list.size());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testAddByIndex() {
        list.addLast("A");
        list.addLast("C");
        list.add(1, "B");

        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void testRemoveFirst() {
        list.addLast("A");
        list.addLast("B");

        String removed = list.removeFirst();
        assertEquals("A", removed);
        assertEquals(1, list.size());
        assertEquals("B", list.getFirst());
    }

    @Test
    void testRemoveLast() {
        list.addLast("A");
        list.addLast("B");

        String removed = list.removeLast();
        assertEquals("B", removed);
        assertEquals(1, list.size());
        assertEquals("A", list.getLast());
    }

    @Test
    void testRemoveByIndex() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        String removed = list.remove(1);

        assertEquals("B", removed);
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
    }

    @Test
    void testGetThrowsWhenEmpty() {
        assertThrows(NoSuchElementException.class, () -> list.getFirst());
        assertThrows(NoSuchElementException.class, () -> list.getLast());
    }

    @Test
    void testIndexOutOfBounds() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(3, "X"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(2));
    }
}
