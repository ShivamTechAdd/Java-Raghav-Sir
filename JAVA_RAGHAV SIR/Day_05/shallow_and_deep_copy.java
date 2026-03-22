package Day_05;

import java.util.Arrays;

public class shallow_and_deep_copy {
    public static void main(String[] args) {
        int[] arr={12,34,56,35,67};
        int[] x=arr; //x is shallow copy of arr;
        x[0]=100;
        System.out.println(arr[0]);

        // deep copy
        int[] crr={2,5,7,9,11};
        int [] drr=Arrays.copyOf(crr, crr.length);
        drr[0]=100;
        System.out.println(crr[0]);
    }
}
