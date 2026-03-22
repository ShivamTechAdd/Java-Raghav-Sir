package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

public class basic {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<Integer>(); //1d bilkul ll jaise
        ArrayList<String> list2=new ArrayList<>();
        ArrayList<Boolean> list3=new ArrayList<>();

        //add elements
        list.add(0);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list);

        //get
        int ele=list.get(0);
        System.out.println(ele);
        int ele2=list.get(3);
        System.out.println(ele2);

        //add ele in between
        list.add(1,1);
        System.out.println(list);

        //set ele
        list.set(0,5);
        System.out.println(list);

        //delete ele
        list.remove(4);
        System.out.println(list);
        //size
        int size=list.size();
        System.out.println(size);

        //iterate
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();

        //sorting
        Collections.sort(list);
        System.out.println(list);

        Integer[] arr={1,2,3,4,5};
        ArrayList<Integer>list4=new ArrayList<>(Arrays.asList(arr));
        Integer[] crr=list4.toArray(new Integer[0]);

        ArrayList<String> students=new ArrayList<>();
        students.add("Adarsh");
        students.add("Shivam");
        students.add("Ankit");
        students.add("Mishra");
        students.add("Ojha");

        System.out.println(students.getFirst());
        System.out.println(students.getLast());

        System.out.println(students.get(4));
        students.removeLast();
        students.remove(0);

        // students.clear(); 

        boolean flag=students.contains("Adarsh");
        System.out.println(flag);

        System.out.println();

        for(String str:students){
            System.out.println(str);
        }
        
        Iterator<Integer> it=list.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        
    }

}
