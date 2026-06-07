// Stack Implementation using Array
class StackArray<T> {
    private Object[] arr;
    private int top;
    private int capacity;

    public StackArray(int capacity) {
        this.capacity = capacity;
        arr = new Object[capacity];
        top = -1;
    }

    public void push(T data) {
        if (top == capacity - 1) throw new StackOverflowError("Stack is full");
        arr[++top] = data;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1) throw new RuntimeException("Stack is empty");
        return (T) arr[top--];
    }

    public void display() {
        for (int i = 0; i <= top; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}

// Stack Implementation using Linked List
class StackLinkedList<T> {
    private Node<T> top;

    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (top == null) throw new RuntimeException("Stack is empty");
        T data = top.data;
        top = top.next;
        return data;
    }

    public void display() {
        Node<T> curr = top;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }
}

// Queue Implementation using Array
class QueueArray<T> {
    private Object[] arr;
    private int front, rear, capacity;

    public QueueArray(int capacity) {
        this.capacity = capacity;
        arr = new Object[capacity];
        front = 0;
        rear = -1;
    }

    public void enqueue(T data) {
        if (rear == capacity - 1) throw new RuntimeException("Queue is full");
        arr[++rear] = data;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (front > rear) throw new RuntimeException("Queue is empty");
        return (T) arr[front++];
    }

    public void display() {
        for (int i = front; i <= rear; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}

// Queue Implementation using Linked List
class QueueLinkedList<T> {
    private Node<T> front, rear;

    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public T dequeue() {
        if (front == null) throw new RuntimeException("Queue is empty");
        T data = front.data;
        front = front.next;
        if (front == null) rear = null;
        return data;
    }

    public void display() {
        Node<T> curr = front;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }
}

// Circular Queue Implementation using Array
class CircularQueue<T> {
    private Object[] arr;
    private int front, rear, size, capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new Object[capacity];
        front = size = 0;
        rear = -1;
    }

    public void enqueue(T data) {
        if (size == capacity) throw new RuntimeException("Queue is full");
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (size == 0) throw new RuntimeException("Queue is empty");
        T data = (T) arr[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }
    
    public void display() {
        if (size == 0) return;
        int count = 0;
        int i = front;
        while (count < size) {
            System.out.print(arr[i] + " ");
            i = (i + 1) % capacity;
            count++;
        }
        System.out.println();
    }
}

// Priority Queue Implementation using Array (Min-Priority)
class PriorityQueueArray<T extends Comparable<T>> {
    private Object[] arr;
    private int size;

    public PriorityQueueArray(int capacity) {
        arr = new Object[capacity];
        size = 0;
    }

    public void enqueue(T data) {
        if (size == arr.length) throw new RuntimeException("Queue is full");
        int i;
        for (i = size - 1; i >= 0; i--) {
            @SuppressWarnings("unchecked")
            T curr = (T) arr[i];
            // Shift elements smaller than data to the right (Descending order)
            if (data.compareTo(curr) > 0) { 
                arr[i + 1] = arr[i];
            } else {
                break;
            }
        }
        arr[i + 1] = data;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (size == 0) throw new RuntimeException("Queue is empty");
        // Array is sorted descending, so smallest is at the end
        return (T) arr[--size]; 
    }
    
    public void display() {
        for(int i = size - 1; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();
    }
}

public class StacksAndQueues {
    public static void main(String[] args) {
        System.out.println("--- Stack (Array) ---");
        StackArray<Integer> sa = new StackArray<>(5);
        sa.push(1); sa.push(2); sa.push(3);
        sa.display();
        System.out.println("Popped: " + sa.pop());

        System.out.println("\n--- Stack (Linked List) ---");
        StackLinkedList<Integer> sll = new StackLinkedList<>();
        sll.push(10); sll.push(20);
        sll.display();
        System.out.println("Popped: " + sll.pop());

        System.out.println("\n--- Queue (Array) ---");
        QueueArray<Integer> qa = new QueueArray<>(5);
        qa.enqueue(100); qa.enqueue(200);
        qa.display();
        System.out.println("Dequeued: " + qa.dequeue());

        System.out.println("\n--- Queue (Linked List) ---");
        QueueLinkedList<Integer> qll = new QueueLinkedList<>();
        qll.enqueue(1000); qll.enqueue(2000);
        qll.display();
        System.out.println("Dequeued: " + qll.dequeue());
        
        System.out.println("\n--- Circular Queue ---");
        CircularQueue<Integer> cq = new CircularQueue<>(3);
        cq.enqueue(1); cq.enqueue(2); cq.enqueue(3);
        System.out.println("Dequeued: " + cq.dequeue());
        cq.enqueue(4);
        cq.display();

        System.out.println("\n--- Priority Queue (Array) ---");
        PriorityQueueArray<Integer> pq = new PriorityQueueArray<>(5);
        // Inserting elements in random order
        pq.enqueue(30); pq.enqueue(10); pq.enqueue(20); 
        pq.display();
        System.out.println("Dequeued highest priority (smallest): " + pq.dequeue());
    }
}
