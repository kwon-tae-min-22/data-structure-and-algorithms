package org.review.core;

import java.util.Comparator;

public class LinkedList<E> {
    class Node<E> {
        private E data;
        private Node<E> next;

        Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<E> head;
    private Node<E> crnt;

    public LinkedList() {
        head = crnt = null;
    }

    public E search(E obj, Comparator<? super E> c) {
        Node<E> ptr = head;

        while (ptr != null) {
            if (c.compare(obj, ptr.data) == 0) {
                crnt = ptr;
                return ptr.data;
            }
        }
        return obj;
    }

    public void addFirst(E obj) {
        Node<E> ptr = head; // 첫번째 실행: null, 두번째 실행: 앞선 addFirst(a)
        head = crnt = new Node<E> (obj, ptr); // 첫번째 실행: (1, null), 두번째 실행 (2, a 값을 넣을 때 만든 Node<E>의 참조값)
    }

    public void addLast(E obj) {
        if (head == null)
            addFirst(obj);
        else {
            Node<E> ptr = head;
            while (ptr.next != null)
                ptr = ptr.next;
            crnt = ptr.next = new Node<E>(obj, null);
        }
    }
    private void removeFirst() {
        if (head != null) {
            head = crnt = head.next;
        }
    }

    public void removeLast() {
        if (head != null) {
            if (head.next == null)
                removeFirst();
            else {
                Node<E> ptr = head;
                Node<E> pre = head;

                while (ptr.next != null) {
                    pre = ptr;
                    ptr = ptr.next;
                }
                pre.next = null;
                crnt = pre;
            }
        }
    }

    public void remove(Node p) {
        if (head != null) {
            if (p == null) {
                removeFirst();
            } else {
                Node<E> ptr = head;
                while (ptr.next != p) {
                    ptr = ptr.next;
                    if (ptr == null) return;
                }
                System.out.println("p.next.data: " + p.next.data);
                ptr.next = p.next;
                crnt = ptr;
            }
        }
    }

    public void removeCurrentNode() {
        System.out.println("crnt.data: " + crnt.data);
        remove(crnt);
    }

    public void clear() {
        while (head != null)
            removeFirst();
        crnt = null;
    }

    public boolean next() {
        if (crnt == null || crnt.next == null)
            return false;
        crnt = crnt.next;
        return true;
    }

    public void printCurrentData() {
        Node<E> ptr = head;
        System.out.println("head: " + head);
        System.out.println("ptr.data: " + ptr.data);
        System.out.println("head.data: " + head.data);
        System.out.println("crnt.data: " + crnt.data);
        System.out.println();
    }

    public void printList() {
        Node<E> ptr = head;
        while (ptr != null) {
            System.out.println(ptr.data);
            ptr = ptr.next;
        }
    }

    public void purge(Comparator<? super E> c) {
        // 가장 앞쪽의 노드만 남기고 모두 삭제
        System.out.println("purge");
        Node<E> ptr = head;
        while (ptr != null) {
            int count = 0;
            Node<E> ptr2 = ptr;
            Node<E> pre = ptr;

            while (pre.next != null) {
                ptr2 = pre.next;
                if (c.compare(ptr.data, ptr2.data) == 0) {
                    pre.next = ptr2.next;
                    count++;
                } else {
                    pre = ptr2;
                }
            }
            if (count == 0) {
                ptr = ptr.next;
            } else {
                Node<E> temp = ptr;
                remove(ptr);
                ptr = temp.next;
            }
        }

    }


    public static void main(String[] args) {
        Integer a = 1;
        Integer b = 2;
        Integer c = 3;
        Integer d = 4;
        Integer e = 5;

        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(a);
        list.addFirst(b);
        list.addLast(c);
        list.addLast(d);
        list.addFirst(e);
        list.printList();
        list.removeCurrentNode();
    }
}