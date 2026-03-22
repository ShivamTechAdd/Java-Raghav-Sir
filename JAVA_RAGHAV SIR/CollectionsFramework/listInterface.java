package CollectionsFramework;

import java.util.ArrayList;
import java.util.List;

public class listInterface {
    public static void main(String[] args) {
        ArrayList<Integer> arr  = new ArrayList<>();
        List<String> brr = new ArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);
        System.out.println(arr.get(1));
        System.out.println(arr.size());

    }
}
