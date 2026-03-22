import java.util.*;
public class string_01 {

    public static void change(String str){
        str="Bojha";
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //charcter array
        char[] arr={'A','D','A','R','S','H'};
        for(char ch:arr)
            System.out.print(ch+" ");
        System.out.println();
        //string as data type
        String s="ADARSH";
        System.out.println(s.length());

        //input

        // System.out.print("Enter name-> ");
        // String s1=sc.next();
        // System.out.println(s1);
       
       /*System.out.print("Enter name-> ");
        String s1=sc.next();
        System.out.println(s1);*/ 

        String s3="Shivam";
        char ch=s3.charAt(0);
        System.out.println(ch+"\n");
       
        for(int i=0;i<s3.length();i++){
            System.out.print(s3.charAt(i)+" ");
        }
        System.out.println();
       
        //passing string to method
        String name="Ojha";
        System.out.println(name);
        change(name); //not pass by refrence pass by value
        System.out.println(name);

        //build in methods of string
        String str="Adarsh Ojha";
        System.out.println(str.indexOf('a'));
        System.out.println(str.indexOf(' '));
        System.out.println(str.lastIndexOf('a'));
        System.out.println(str.indexOf('b'));

        System.out.println(str.toLowerCase());
        System.out.println(str.contains("Ojha"));

        System.out.println(str.startsWith("Ada"));
        System.out.println(str.endsWith("ha"));

        String a="raghav";
        String b="preetooo";
        System.out.println(a.compareTo(b)); //lexicographicaly means by ASCII Value;
        // System.out.println(a.concat(b));
        a=a.concat(b);
        System.out.println(a);

    }
}
