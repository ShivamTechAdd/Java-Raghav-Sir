package Day_9;

class Node{
    int val;
    Node next;

    Node(int val){
        this.val=val;
        this.next=null;
    }
}

class LinkList{ //data structure
    Node head; //null
    Node tail; //null

    void addATTail(int x){
        Node temp=new Node(x);
        if(tail==null) head=tail=temp;
        else{
            tail.next=temp;
            tail=temp;
        }
    }
    void addAtHead(int x){
        Node temp=new Node(x);
       if(head==null) head=tail=temp;
       else{
        temp.next=head;
        head=temp;
       }
    }

    void deleteATHead(){
        if(head!=null) head=head.next;
    }

    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println();
    }


}


public class LikedListDs {
    public static void main(String[] args) {
        LinkList ll=new LinkList();
        ll.addATTail(10);
        ll.addATTail(20);
        ll.addATTail(30);
        ll.display();
        ll.addAtHead(59);
        ll.addAtHead(108);
        ll.addAtHead(40);
        ll.addAtHead(84);
        ll.display();

        //delete
        ll.deleteATHead();
        ll.display();

        
    }
}
