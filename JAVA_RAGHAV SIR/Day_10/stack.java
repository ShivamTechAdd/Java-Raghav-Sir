package Day_10;
import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<String>st=new Stack<>();
        st.push("Adarsh");
        st.push("Ojha");
        st.push("shivam");
        st.push("Mitra");
        System.out.println(st);
        System.out.println(st.size());
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop());
        String str=st.pop();
        System.out.println(st);
        st.push("Adarsh");
        st.push("Ojha");
        st.push("shivam");

        
    }
}
