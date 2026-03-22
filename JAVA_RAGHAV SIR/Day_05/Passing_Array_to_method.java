package Day_05;

public class Passing_Array_to_method {

    public static void change(int[] x) { 
       x[2]=99;
       for (int i = 0; i < x.length; i++) {
            x[i] = x[i] * 2;
        }
    }

    public static void main(String[] args) {
        int[] x = {1, 2, 3, 4, 56, 7};
        change(x);   // Passing array to the method

        // Display updated array
        System.out.println(x[2]);

        for (int val : x) {
            System.out.print(val + " ");
        }
    }
}
