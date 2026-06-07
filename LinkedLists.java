// Node for Singly and Circular Linked Lists
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List
class DNode<T> {
    T data;
    DNode<T> prev;
    DNode<T> next;

    DNode(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// Singly Linked List Implementation
class SinglyLinkedList<T> {
    private Node<T> head;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void display() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Doubly Linked List Implementation
class DoublyLinkedList<T> {
    private DNode<T> head;

    public void add(T data) {
        DNode<T> newNode = new DNode<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        DNode<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        newNode.prev = current;
    }

    public void display() {
        DNode<T> current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Circular Linked List Implementation
class CircularLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head; // Point to itself
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head; // Point back to head
    }

    public void display() {
        if (head == null) return;
        Node<T> current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);
        System.out.println("(head)");
    }
}

// Main class to demonstrate Linked Lists
public class LinkedLists {
    public static void main(String[] args) {
        System.out.println("--- Singly Linked List ---");
        SinglyLinkedList<Integer> sll = new SinglyLinkedList<>();
        sll.add(10);
        sll.add(20);
        sll.add(30);
        sll.display();

        System.out.println("\n--- Doubly Linked List ---");
        DoublyLinkedList<String> dll = new DoublyLinkedList<>();
        dll.add("A");
        dll.add("B");
        dll.add("C");
        dll.display();

        System.out.println("\n--- Circular Linked List ---");
        CircularLinkedList<Double> cll = new CircularLinkedList<>();
        cll.add(1.1);
        cll.add(2.2);
        cll.add(3.3);
        cll.display();
    }
}
