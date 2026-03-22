package Day_11;

class QueueLL {

    // Node structure
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front, rear;
    private int size;

    public QueueLL() {
        front = rear = null;
        size = 0;
    }

    // Add element to the queue
    public void add(int x) {
        Node newNode = new Node(x);

        if (rear == null) {        // empty queue
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Remove element from queue
    public int remove() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }

        int val = front.data;
        front = front.next;

        if (front == null) rear = null; // queue became empty

        size--;
        return val;
    }

    // Get the front element
    public int peek() {
        if (front == null) {
            throw new RuntimeException("Queue is empty");
        }
        return front.data;
    }

    // Is queue empty
    public boolean isEmpty() {
        return front == null;
    }

    // Return size
    public int size() {
        return size;
    }
}


public class queueImpl {
    public static void main(String[] args) {
        QueueLL q = new QueueLL();
        q.add(10);
        q.add(20);
        q.add(30);

        System.out.println(q.remove()); // 10
        System.out.println(q.peek());    // 20
        System.out.println(q.size());    // 2
    }
}
