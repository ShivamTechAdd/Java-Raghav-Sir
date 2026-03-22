package Day_05;
import java.util.*;

public class Array_1d02 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int[] arr={1,3,4,5,6,7};
        // int n=arr.length;
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        System.out.print("Enter the size of array:-");
        int n=sc.nextInt();

        int[] arr=new int[n]; //defoult 0;
        System.out.print("Enter ele of array:- ");
        for (int idx = 0; idx < arr.length; idx++) {
            arr[idx]=sc.nextInt();
        }

        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx]<0) System.out.print(arr[idx]+" ");
        }

        
    }
}
