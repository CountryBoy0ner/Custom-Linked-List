package com.Tsimur.CustomLinkedList;

public interface LinkedList<E> {
    int size();
    void addFirst(E element);
    void add(int index, E element);
    void addLast(E element);
    E getFirst();
    E getLast();
    E get(int index);
    E removeFirst();
    E removeLast();
    E remove(int index);
}