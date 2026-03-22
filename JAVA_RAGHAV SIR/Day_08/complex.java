package Day_08;
class complexNoumber{
    int x;
    int y;

    public complexNoumber(int x,int y) {
        this.x=x;
        this.y=y;
    }

    public complexNoumber() {}
    
    void print(){
        if(y>=0) System.out.println(x+" + "+y+"i");
        else System.out.println(x+" - "+(-y)+"i");
    }
    void add(complexNoumber z2){
        this.x+=z2.x;
        this.y+=z2.y;
    }

    void multiply(complexNoumber z){
        this.x=x*z.x-y*z.y;
        this.y=x*z.y+y*z.x;
    }

}


public class complex {
    public static void main(String[] args) {
        complexNoumber z1=new complexNoumber(2, -5);
        complexNoumber z2=new complexNoumber(2, 7);
        z1.print();
        z2.print();

        //to add
        z1.add(z2);
        z1.print();

        z1.multiply(z2);
        z1.print();

    }
}
