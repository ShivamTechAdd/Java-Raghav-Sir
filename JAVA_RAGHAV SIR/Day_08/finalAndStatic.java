package Day_08;

class Cricketer{
    final String country="India";
    int runs;
    String name;
    static double avg =8.9900;

    public static  void print(){
        System.out.println("Ram ji ki jai");
    }
}

public class finalAndStatic {
    public static void main(String[] args) {
        Cricketer c1=new Cricketer();
        System.out.println(c1.country);
        c1.print();
        finalAndStatic f1=new finalAndStatic();
        f1.fun1();
        fun2();
    }


    public void fun1(){
        System.out.println("Hello Ajjet");
    }
  
    public static void fun2(){
        System.out.println("Hello ojha ji");
    }
}
