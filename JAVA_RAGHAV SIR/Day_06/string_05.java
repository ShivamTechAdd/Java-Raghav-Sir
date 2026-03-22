public class string_05 {
    public static void main(String[] args) {
        String s1="Raghav";
        s1+=" garg";
        String s2=new String(s1);
        System.out.println(s1.equals(s2)); //true
        System.out.println(s1==s2); //false becouse locations compared;

        String a="Ojha";
        String b="Ojha";
        System.out.println(a==b); //true;

        
    }
}
