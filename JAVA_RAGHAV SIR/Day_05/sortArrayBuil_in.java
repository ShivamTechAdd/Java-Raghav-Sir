package Day_05;
import java.util.*;

public class sortArrayBuil_in {

    public static void print(int[] arr){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        //sort
        int[] arr=new int[5];
        int count=30;
        for(int i=0;i<arr.length;i++){
            arr[i]=count--;
        }
        print(arr);

        // now sort
        Arrays.sort(arr);
        print(arr);


        //vector or ArrayList
        
         Vector<Integer> v = new Vector<>();

        // Adding elements
        v.add(10);
        v.add(20);
        v.add(30);

        System.out.println("Vector elements: " + v);

        // Accessing elements
        System.out.println("Element at index 1: " + v.get(1));

        // Updating element
        v.set(1, 25);
        System.out.println("After updating: " + v);

        // Removing element
        v.remove(0);
        System.out.println("After removing index 0: " + v);

        // Size of vector
        System.out.println("Size: " + v.size());
    }
}
