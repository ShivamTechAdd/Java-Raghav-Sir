package Day_08;
import java.util.*;

class collegStudent{ //khud ka data type;
        String name;
        int rno;
        double cgpa;
    }

public class oops_01 {
    public static class student{ //khud ka data type;
        String name;
        int rno;
        double cgpa;

        void print(){
            System.out.println(name+" "+rno+" "+cgpa);
        }
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        student s=new student();
        s.name="Adarsh";
        s.rno=2220837;
        s.cgpa=8.50;
         
        student s2=new student();
        s2.name="shiavm";
        s2.rno=2220926;
        s2.cgpa=8.90;

        student s3=new student();
        s3.name="Ankit";
        // s3.rno=sc.nextInt(); also held
        s3.rno=2220856;
        s3.cgpa=6.88;

        System.out.println(s.name);
        s3.cgpa=7.5;
        System.out.println(s3.cgpa);

        // ek sath print and maja a a gya;
        s.print();
        s2.print();
        s3.print();

    }
}
