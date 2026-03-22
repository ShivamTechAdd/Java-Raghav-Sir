public class string_02 {
    public static void main(String[] args) {
        //String + int/char/string
        String a="Adarsh";
        a=a + " Ojha";
        System.out.println(a);
        a+=10;
        System.out.println(a);
        a+='.';
        System.out.println(a);

        System.out.println("Adarsh"+10+20); // left to right;
        System.out.println(10+20+"Adarsh");
        System.out.println('A'+2+"Ojha");

        //int to string

        int n=585958;
        String str2="";
        str2+=n;

        String c=Integer.toString(n);
        System.out.println(c);
    }
}
