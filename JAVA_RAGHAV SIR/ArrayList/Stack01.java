package ArrayList;
import java.util.Stack;

public class Stack01 {
public static void main(String[] args) {
    Stack<Integer>st=new Stack<>();
    st.push(22);
    st.push(67);
    st.push(44);
    st.pop();
    System.out.println(st.peek());
    
}
}
