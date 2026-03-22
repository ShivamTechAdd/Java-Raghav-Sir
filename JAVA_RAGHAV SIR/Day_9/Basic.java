package Day_9;

class Node{
    int val;
    Node next;

    Node(int val){
        this.val=val;
        this.next=null;
    }
}


public class Basic {
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println();
    }

    public static void displayRec(Node head){
        Node temp=head;
        if(temp==null) return;
        System.out.print(temp.val+"->");
        displayRec(temp.next);
    }

    public static void main(String[] args) {
        // 10 20 30 40 50
        Node a=new Node(10);
        Node b=new Node(20);  
        Node c=new Node(30);
        Node d=new Node(40); 
        Node e=new Node(50); 
        //connect link
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=null;

        System.out.println(a);
        //display
        display(a);
        displayRec(a);
        System.out.println();


    }
}
