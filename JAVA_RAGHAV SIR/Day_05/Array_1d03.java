package Day_05;

public class Array_1d03 {

public static void change(int[] x){
    x[2]=90;
}

 public static void main(String[] args) {
    double[] arr1=new double[8];
    String[] str=new String[4];
    char[] ch=new char[5];

    //passing array to method;
    int[] arr={1,2,3,4,5,6,7,8};
    change(arr);
    System.out.println(arr[2]);
    
 }   
}
