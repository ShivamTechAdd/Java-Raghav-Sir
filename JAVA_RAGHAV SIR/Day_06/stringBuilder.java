public class stringBuilder {
    public static void main(String[] args) {
        // ArrayList<Character> str=new ArrayList<>();
        // str.add('a');

        //string builder
        StringBuilder str=new StringBuilder("Raghav");
        System.out.println(str);
        str.append(" Garg");
        System.out.println(str);

        System.out.println(str.length() +" "+str.capacity());

        str.setCharAt(1, 'O');
        System.out.println(str);

        //reverse string builder
        StringBuilder st=new StringBuilder("Adarsh");
        System.out.println(st);

        st.reverse();
        System.out.println(st);

        String s="Aditya";
        StringBuilder t=new StringBuilder(s);
        t.reverse();
        s=t.toString();
        System.out.println(s);

    }
}
