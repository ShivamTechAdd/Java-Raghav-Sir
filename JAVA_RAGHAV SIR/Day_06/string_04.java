

public class string_04 {
    public static void main(String[] args) {
        //subtrings of strings

        String s="Raghav";
        System.out.println(s);
        s="Madhav";
        System.out.println(s);
        // s.charAt(0)='m'; immutability;

        String s1="Jaishankar";
        System.out.println(s1.substring(3));
        System.out.println(s1.substring(0,5));
        System.out.println(s1.substring(1,s1.length()-1));
        System.out.println("\n");
        //print all substring
        String str="Adarsh";
        for(int i=1;i<=str.length();i++){
            System.out.println(str.substring(0,i));
        }
        System.out.println("\n");
        //or

        // Total substrings of length n = n*(n+1)/2
        int total = str.length() * (str.length() + 1) / 2;
        String[] ssr = new String[total];

        int idx = 0;
        for (int i = 0; i < str.length(); i++) {
            String temp="";
            for (int j = i; j < str.length(); j++) {
                temp+=str.charAt(j);
                ssr[idx++] = temp;
            }
            System.out.println("\n"+"\n");
        }

        // print all substrings
        for (String st : ssr) {
            System.out.println(st);
        }

    }
}
