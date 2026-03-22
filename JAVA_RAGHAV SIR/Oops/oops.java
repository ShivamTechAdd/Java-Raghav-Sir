package Oops;

class Pen{
    String color;
    String type;

    Pen(){
        System.out.println("Cons called.");
    }

    public void write(){
        System.out.println("Writing something");
    }
    public void printColor(){
        System.out.println(this.color);
    }

}

public class oops {
    public static void main(String[] args) {
        Pen pen1=new Pen();
        pen1.color="Red";
        pen1.type="Ball_point";

        pen1.write();
        pen1.printColor();

        
        
    }
}
