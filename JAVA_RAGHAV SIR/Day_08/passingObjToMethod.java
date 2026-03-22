package Day_08;

public class passingObjToMethod {
    public static class Car{ //class can be user defined data type and data stucture as well;
        int seats;
        String name;
        double length;
        String type;
        int tourque;

        void print(){
            System.out.println(seats+" "+name+" "+length+" "+type+" "+tourque);
        }

    }

    public static void main(String[] args) {
        Car c1=new Car();
        c1.length=3.99;
        c1.name="Kia sonet";
        c1.seats=5;
        c1.tourque=178;
        c1.type="suv";

        change(c1);
        System.out.println(c1.seats);

        c1.print();
    }

    private static void change(Car x){ //obj are pass by reffrence
        x.seats=4;
    }


}
