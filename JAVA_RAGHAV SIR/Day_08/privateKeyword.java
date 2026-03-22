package Day_08;

class Students{
        String name;
        private int rno;
        double cgpa;

        private void print(){
            System.out.println(name+" "+rno+" "+cgpa);
        }
        public void p(){ //getter
            print();
        }
        //getter
        int gerRno(){
            return rno;
        }
        void setRno(int x){
            rno=x;
        }

    }

public class privateKeyword {

    public static void main(String[] args) {
        Students s1=new Students();
        // s1.rno=18;
        // s1.print();
        s1.p();
        s1.cgpa=9.09;
        s1.name="Shivam";
        // System.out.println(s1.rno);
        System.out.println(s1.gerRno());
        s1.setRno(37);
        System.out.println(s1.gerRno());

        
    }
}
