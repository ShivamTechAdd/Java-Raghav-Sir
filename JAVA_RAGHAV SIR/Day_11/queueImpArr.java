package Day_11;

import java.util.ArrayList;

class QueueAL {
    private ArrayList<Integer> list;

    public QueueAL() {
        list = new ArrayList<>();
    }

    // Add element to end (enqueue)
    public void add(int x) {
        list.add(x);
    }

    // Remove element from front (dequeue)
    public int remove() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.remove(0); // shifts remaining elements
    }

    // Peek first element
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.get(0);
    }

    // Is queue empty
    public boolean isEmpty() {
        return list.size() == 0;
    }

    // Queue size
    public int size() {
        return list.size();
    }
}


public class queueImpArr {
    public static void main(String[] args) {
        QueueAL q = new QueueAL();

        q.add(10);
        q.add(20);
        q.add(30);

        System.out.println(q.remove()); // 10
        System.out.println(q.peek());    // 20
        System.out.println(q.size());    // 2
    }
}
