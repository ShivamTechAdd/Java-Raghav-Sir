package Day_08;

class Car{ //class can be user defined data type and data stucture as well;
        int seats;
        String name;
        double length;
        int[] price;

       Car(int x,String s,double d,int cp){ //defoult cons
            seats=x;
            name=s;
            length=d;
            price=new int[x];
       }

        void print(){
            System.out.println(seats+" "+name+" "+length);
        }

    }


public class constructor {
    public static void main(String[] args) {
        Car c1=new Car(5,"Kiya",3.99,5650000);
        System.out.println(c1.name);
        c1.print();
        Car c2=new Car(5, "Hondai", 5.7, 89000000);
        c2.print();

        
    }
}
