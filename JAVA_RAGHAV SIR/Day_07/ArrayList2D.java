package Day_07;
import java.util.*;
public class ArrayList2D {
    public static void main(String[] args) {
         // Create a 2D ArrayList
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        // Initialize 3 rows
        for (int i = 0; i < 3; i++) {
            arr.add(new ArrayList<>()); // add empty inner list
        }

        // Add elements to each row
        arr.get(0).add(1);
        arr.get(0).add(2);
        arr.get(0).add(3);

        arr.get(1).add(4);
        arr.get(1).add(5);
        arr.get(1).add(6);

        arr.get(2).add(7);
        arr.get(2).add(8);
        arr.get(2).add(9);

        // Print entire 2D ArrayList
        System.out.println(arr);

        // Access single element
        System.out.println("Element at row 1, col 2 = " + arr.get(1).get(2));

        // Modify element
        arr.get(1).set(2, 99);
        System.out.println("After modification: " + arr);

        // Remove element
        arr.get(0).remove(1); // removes element at index 1 in row 0
        System.out.println("After removing from row 0: " + arr);

        // Print using loops
        System.out.println("Matrix form:");
        for (ArrayList<Integer> row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

        // Replace element at row 1, col 2 (0-based)
       System.out.println(arr.get(1).set(2, 99));
    }
}
