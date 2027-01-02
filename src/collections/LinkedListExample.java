package collections;

import java.util.LinkedList;

public class LinkedListExample {

    public static void main(String[] args) {
        LinkedList<Node<String>> list = new LinkedList<>();

        Node<String> head = new Node<>();
        head.item = "Anand";
        Node<String> second = new Node<>();
        second.item = "Joy";
        head.next = second;
        Node<String> third = new Node<>();
        third.item = "Ron";
        second.next = third;

        Node<String> last = new Node<>();
        last.item = "Last";
        third.next = last;

        Node<String> first = new Node<>();
        first.item = "First";
        first.next = head;

        list.add(head);
        list.add(second);
        list.add(third);
        list.addFirst(first);
        list.addLast(last);

        list.forEach(node -> {
            System.out.println(node.item);
            System.out.println(node.prev != null ? node.prev.item : "null");
        });


        System.out.println(list);
    }

    private static class Node<E> {
        E item;
        Node<E> next;
        Node<E> prev;
    }
}
