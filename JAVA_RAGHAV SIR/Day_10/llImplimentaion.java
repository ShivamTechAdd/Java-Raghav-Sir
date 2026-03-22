package Day_10;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}

class myStack{
    Node head;
    int len;

    int peek(){
         if(head==null){
            System.out.println("Stack is empty.");
            return -1;
        }
        return head.val;
    }

    int pop(){
        if(head==null){
            System.out.println("Stack underflow");
            return -1;
        }
        int top=head.val;
        head=head.next;
        len--;
        return top;
    }

    void push(int x){
        Node t=new Node(x);
        if(len==0) head=t;
        else{
            t.next=head;
        head=t;
        len++;
        }
        len++;
    }
    
    int size(){
        return len;
    }

    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}

public class llImplimentaion {
    public static void main(String[] args) {
        myStack st=new myStack();
        st.push(40);
        st.push(30);
        st.push(50);
        st.push(60);
        st.push(70);
        st.push(80);
        System.out.println(st.peek());
        int ele=st.pop();
        System.out.println(ele);
        System.out.println(st.size());
        st.display();
    }
}
