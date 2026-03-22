package Day_08;

public class polynorphism {
    public static class Dog{
        void speak(){
            System.out.println("Bhaou Bhaou");
        }
    }
    public static class Cat{
        void speak(){
            System.out.println("Mewon Mewon");
        }
    }
    public static class Lion{
        void speak(){
            System.out.println("GRRRRRRR");
        }
    }
    public static class Pikachu{
        void speak(){
            System.out.println("Pika Pika");
        }
    }
    public static class Human{
        void speak(){
            System.out.println("Jia shree Ram");
        }
    }


    public static void main(String[] args) {
        Human h=new Human();
        Pikachu p=new Pikachu();
        Dog d=new Dog();
        Cat c=new Cat();
        Lion l=new Lion();

        d.speak();
        c.speak();
        h.speak();
        p.speak();
        l.speak();
    }



}
