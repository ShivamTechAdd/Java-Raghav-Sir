package Day_08;


class Parent {
    void showParent() {
        System.out.println("This is the parent class.");
    }
}

class Child extends Parent {
    void showChild() {
        System.out.println("This is the child class.");
    }

    Child() {
        super(); // calls Parent constructor
        System.out.println("Child constructor");
    }
}

public class inheritence {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.showParent();  // inherited method
        obj.showChild();   // child class method
    }
}
