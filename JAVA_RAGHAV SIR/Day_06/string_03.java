public class string_03 {
    public static void main(String[] args) {
        int n=35353;
        int cunt=0;
        String s="";
        s+=n;
        System.out.println(s.length());

        double d=0000.656400000;
        String t="";
        t+=d;
        System.out.println(t.length());

        //string to int
        String str="2005";
        int noumber=Integer.parseInt(str);
        System.out.println(noumber+2);

        //string to char array;
        String b="Raghav";
        char[] arr=b.toCharArray();

        for(char ch:arr) System.out.print(ch+" ");
        System.out.println();

    }
}
