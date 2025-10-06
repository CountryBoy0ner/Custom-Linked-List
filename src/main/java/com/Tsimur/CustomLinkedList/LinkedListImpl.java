package com.Tsimur.CustomLinkedList;


import java.util.NoSuchElementException;

public class LinkedListImpl<E> implements LinkedList<E> {
    int size = 0;
    Node<E> first;
    Node<E> last;

    public LinkedListImpl() {
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public void addFirst(E element) {
        Node<E> temp = first;
        first = new Node<>(null, element, temp);
        if (temp != null) {
            temp.prev = first;
        } else {
            last = first;
        }
        size++;
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        if (index == size) {
            addLast(element); // реализуешь позже
            return;
        }
        Node<E> temp;
        if (index < (size / 2)) {
            temp = first;
            for (int i = 0; i < index; i++) temp = temp.next;
        } else {
            temp = last;
            for (int i = size - 1; i > index; i--) temp = temp.prev;
        }
        Node<E> newNode = new Node<>(temp.prev, element, temp);
        temp.prev = newNode;

        if (newNode.prev != null) {
            newNode.prev.next = newNode;
        } else {
            first = newNode;
        }

        size++;
    }


    @Override
    public void addLast(E element) {
        Node<E> temp = last;
        Node<E> currentInsert = new Node<>(temp, element, null);

        last = currentInsert;
        if (temp == null) {
            first = currentInsert;
        } else {
            temp.next = currentInsert;
        }
        size++;
    }

    @Override
    public E getFirst() {
        if (first == null) {
            throw new NoSuchElementException("List is empty");
        }
        return this.first.item;
    }

    @Override
    public E getLast() {
        if (last == null) {
            throw new NoSuchElementException("List is empty");
        }
        return last.item;
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<E> temp;
        if (index < (size / 2)) {
            temp = first;
            for (int i = 0; i < index; i++) temp = temp.next;
        } else {
            temp = last;
            for (int i = size - 1; i > index; i--) temp = temp.prev;
        }

        return temp.item;
    }

    @Override
    public E removeFirst() {
        if (first == null) {
            throw new NoSuchElementException("List is empty");
        }
        E element = first.item;
        Node<E> next = first.next;

        first.item = null;  // helping gc+ (disconnect links)
        first.next = null;

        first = next;
        if (first == null) {
            last = null;
        } else {
            first.prev = null;
        }

        size--;
        return element;
    }


    @Override
    public E removeLast() {
        if (last == null) {
            throw new NoSuchElementException("List is empty");
        }
        E element = last.item;
        Node<E> prev = last.prev;

        last.item = null;
        last.prev = null;

        last = prev;
        if (last == null) {
            first = null;
        } else {
            last.next = null;
        }

        size--;
        return element;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) {
            return removeFirst();
        }

        if (index == size - 1) {
            return removeLast();
        }

        Node<E> temp;
        if (index < (size / 2)) {
            temp = first;
            for (int i = 0; i < index; i++) temp = temp.next;
        } else {
            temp = last;
            for (int i = size - 1; i > index; i--) temp = temp.prev;
        }

        E element = temp.item;
        Node<E> prev = temp.prev;
        Node<E> next = temp.next;

        prev.next = next;
        next.prev = prev;

        temp.item = null;
        temp.prev = null;
        temp.next = null;

        size--;
        return element;
    }
}
