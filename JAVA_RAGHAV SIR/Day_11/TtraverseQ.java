package Day_11;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class TtraverseQ {
     private static void display(Queue<Integer> q){
        int n=q.size();
        for(int i=0;i<n;i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println(); 
    }

    private static void addAtIdx(Queue<Integer> q,int idx,int ele){
        if(idx==0 ||idx>q.size()){
            System.out.println("Invalid index");
            return;
        }

        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        q.add(ele);
        int n=q.size();
       
        for(int i=1;i<=n-idx;i++){
            q.add(q.remove());
        }
    }

    private static int peekEle(Queue<Integer>q,int idx){
        int n=q.size();
        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        int ele=q.peek();
        for(int i=1;i<=n-idx;i++){
            q.add(q.remove());
        }
        return ele;
    }

    private static void remove(Queue<Integer>q,int idx){
        for(int i=1;i<=idx;i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i=1;i<=q.size()-idx;i++){
            q.add(q.remove());
        }
    }

    public static void reverse(Queue<Integer>q){
        Stack<Integer> st=new Stack<>();
        while(q.size()>0){
            st.add(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(10);
        q.add(30);
        q.add(78);
        q.add(47);
        display(q);
        
        addAtIdx(q, 3, 50);
        display(q);
        System.out.println(peekEle(q, 3));
        remove(q, 2);
        display(q);
        reverse(q);
        display(q);
        
    }
}
