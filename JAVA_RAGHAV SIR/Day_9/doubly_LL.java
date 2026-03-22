package Day_9;

class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

class dll {
    ListNode head;
    ListNode tail;
    int size = 0;

    void insertAtHead(int x) {
        ListNode temp = new ListNode(x);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }

    void insertAtTail(int x) {
        ListNode temp = new ListNode(x);
        if (head == null) head = tail = temp;
        else {
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }

    void insertAtIdx(int x,int idx){
        if(idx<=0 || idx>size) return;
        if(idx==0){
            insertAtHead(x);
            return;
        }

        if(idx==size){
            insertAtTail(x);
            return;
        }

        ListNode temp=head;
        for(int i=1;i<idx;i++) temp=temp.next;

        ListNode t=new ListNode(x);
        t.next=temp.next;
        t.prev=temp;
        temp.next=t;
        t.next.prev=t;
    }

    void deleteAtHead() {
        if (head == null) return;
        if (head.next == null) {  // only one node
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    void deleteAtTail() {
        if (head == null) return;
        if (head.next == null) { // only one node
            deleteAtHead();
        } else {
            tail = tail.prev;
            tail.next = null;
            size--;
        }
    }

    void display() {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void displayRev() {
        ListNode temp = tail;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
}

public class doubly_LL {
    public static void main(String[] args) {
        dll list = new dll();

        list.insertAtHead(10);
        list.insertAtHead(20);
        list.insertAtHead(29);
        list.insertAtHead(27);
        list.insertAtHead(25);

        list.display();  
        list.displayRev();

        list.deleteAtHead();
        list.deleteAtTail();

        list.display(); 

        //insert at idx;
        list.insertAtIdx(100, 2);
        list.display();


    }
}
